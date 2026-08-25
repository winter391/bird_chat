package Sender.Impl;

import Entity.BatchReceiveMessageInfo;
import Entity.UserInfo;
import Enums.Terminal;
import Message.GroupMessageClient;
import Message.PrivateMessageClient;
import Redis.RedisString;
import Sender.sender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.*;



@Component
public class RedisSender implements sender
{
    @Autowired
    private RedisTemplate<String,Object> redisTemplate;


    @Override
    public <T> void PrivateMessageSend(PrivateMessageClient<T> Msg)
    {
        Map<String, UserInfo> RedisMap = new LinkedHashMap<>();
        Long receiverId = Msg.getReceiverId();
        for(Integer receiverTerminal:Msg.getReceiverTerminal())
        {
            RedisMap.put(String.join(":", RedisString.USER_ID_WITH_TERMINAL_TO_SERVER_ID,receiverId.toString(),receiverTerminal.toString()),new UserInfo(receiverId,receiverTerminal));
        }
        Map<String,UserInfo> SelfMap = new LinkedHashMap<>();
        for(Terminal terminal:Terminal.values())
        {
            if(terminal.getType().equals(Msg.getSenderInfo().getUserTerminal())) continue;
            SelfMap.put(String.join(":", RedisString.USER_ID_WITH_TERMINAL_TO_SERVER_ID,Msg.getSenderInfo().getUserId().toString(),terminal.getType().toString()),new UserInfo(Msg.getSenderInfo().getUserId(), terminal.getType()));
        }
        List<String> redis_string_lis = new ArrayList<>();
        int receiverCount = RedisMap.size();
        int selfCount = SelfMap.size();
        redis_string_lis.addAll(RedisMap.keySet());
        redis_string_lis.addAll(SelfMap.keySet());
        List<Object> serverid_lis = redisTemplate.opsForValue().multiGet(redis_string_lis);
        List<UserInfo> offlineUserInfo = new ArrayList<>();
        Map<Integer,List<UserInfo>> server_id_to_user_map = new HashMap<>();
        int i =0;
        for(UserInfo userInfo:RedisMap.values())
        {
            if(serverid_lis.get(i)==null)
            {
                offlineUserInfo.add(RedisMap.get(redis_string_lis.get(i)));
            }
            else
            {
                if(!server_id_to_user_map.containsKey((Integer)serverid_lis.get(i)))
                {
                    server_id_to_user_map.put((Integer)serverid_lis.get(i),new ArrayList<UserInfo>());
                    server_id_to_user_map.get((Integer)serverid_lis.get(i)).add(userInfo);
                }
                else
                {
                    server_id_to_user_map.get((Integer)serverid_lis.get(i)).add(userInfo);
                }
            }
            i++;
        }
        Map<Integer,List<UserInfo>> self_server_id_to_user_map = new HashMap<>();
        for(UserInfo userInfo:SelfMap.values())
        {
            if(serverid_lis.get(i)==null)
            {
                continue;
            }
            else
            {
                if(!self_server_id_to_user_map.containsKey((Integer)serverid_lis.get(i)))
                {
                    self_server_id_to_user_map.put((Integer)serverid_lis.get(i),new ArrayList<UserInfo>());
                    self_server_id_to_user_map.get((Integer)serverid_lis.get(i)).add(userInfo);
                }
                else
                {
                    self_server_id_to_user_map.get((Integer)serverid_lis.get(i)).add(userInfo);
                }
            }
            i++;
        }
        for(Map.Entry<Integer,List<UserInfo>> entry:server_id_to_user_map.entrySet())
        {
            PrivatePushMessage(entry.getValue(),Msg.getSenderInfo(),Msg.getMsg(),entry.getKey(),Msg.getReceiveResult());
        }
        for(Map.Entry<Integer,List<UserInfo>> entry:self_server_id_to_user_map.entrySet())
        {
            PrivatePushMessage(entry.getValue(),Msg.getSenderInfo(),Msg.getMsg(),entry.getKey(),false);
        }
        if (Msg.getReceiveResult() && !offlineUserInfo.isEmpty()) {
            // 构造离线结果，回推给业务层
            // 群聊回推 IMListenerType.GROUP_MESSAGE
            // 私聊回推 IMListenerType.PRIVATE_MESSAGE
        }
    }


    private <T> void PrivatePushMessage(List<UserInfo> onlineUserInfo,UserInfo senderInfo,T data,Integer server_id,boolean receiveResult)
    {
        BatchReceiveMessageInfo<T> messageInfo = new BatchReceiveMessageInfo<>();
        messageInfo.setSenderId(senderInfo.getUserId());
        messageInfo.setMessage(data);
        messageInfo.setReceiveUsers(onlineUserInfo);
        messageInfo.setReceiveResult(receiveResult);
        redisTemplate.opsForList().rightPush(String.join(":",RedisString.SERVER_ID_PRIVATETO_RECEIVEMESSAGEINFO,server_id.toString()),messageInfo);
    }

    @Override
    public <T> void GroupMessageSend(GroupMessageClient<T> Msg)
    {
        //构建查询Map，通过构建出来的String语句来在Redis里查询，接收者的的某个终端是否在线
        Map<String, UserInfo> RedisMap = new LinkedHashMap<>();
        for(Long receiverId:Msg.getReceiverId())
        {
            for(Integer receiverTerminal:Msg.getReceiverTerminal())
            {
                RedisMap.put(String.join(":", RedisString.USER_ID_WITH_TERMINAL_TO_SERVER_ID,receiverId.toString(),receiverTerminal.toString()),new UserInfo(receiverId,receiverTerminal));
            }
        }

        Map<String,UserInfo> SelfMap = new LinkedHashMap<>();
        for(Terminal terminal:Terminal.values())
        {
            if(terminal.getType().equals(Msg.getSenderInfo().getUserTerminal())) continue;
            SelfMap.put(String.join(":", RedisString.USER_ID_WITH_TERMINAL_TO_SERVER_ID,Msg.getSenderInfo().getUserId().toString(),terminal.getType().toString()),new UserInfo(Msg.getSenderInfo().getUserId(), terminal.getType()));
        }

        List<String> redis_string_lis = new ArrayList<>();
        int receiverCount = RedisMap.size();
        int selfCount = SelfMap.size();
        redis_string_lis.addAll(RedisMap.keySet());
        redis_string_lis.addAll(SelfMap.keySet());
        List<Object> serverid_lis = redisTemplate.opsForValue().multiGet(redis_string_lis);

        List<UserInfo> offlineUserInfo = new ArrayList<>();
        Map<Integer,List<UserInfo>> server_id_to_user_map = new HashMap<>();
        int i =0;
        for(UserInfo userInfo:RedisMap.values())
        {
            if(serverid_lis.get(i)==null)
            {
                offlineUserInfo.add(RedisMap.get(redis_string_lis.get(i)));
            }
            else
            {
                if(!server_id_to_user_map.containsKey((Integer)serverid_lis.get(i)))
                {
                    server_id_to_user_map.put((Integer)serverid_lis.get(i),new ArrayList<UserInfo>());
                    server_id_to_user_map.get((Integer)serverid_lis.get(i)).add(userInfo);
                }
                else
                {
                    server_id_to_user_map.get((Integer)serverid_lis.get(i)).add(userInfo);
                }
            }
            i++;
        }
        Map<Integer,List<UserInfo>> self_server_id_to_user_map = new HashMap<>();
        for(UserInfo userInfo:SelfMap.values())
        {
            if(serverid_lis.get(i)==null)
            {
                continue;
            }
            else
            {
                if(!self_server_id_to_user_map.containsKey((Integer)serverid_lis.get(i)))
                {
                    self_server_id_to_user_map.put((Integer)serverid_lis.get(i),new ArrayList<UserInfo>());
                    self_server_id_to_user_map.get((Integer)serverid_lis.get(i)).add(userInfo);
                }
                else
                {
                    self_server_id_to_user_map.get((Integer)serverid_lis.get(i)).add(userInfo);
                }
            }
            i++;
        }
        for(Map.Entry<Integer,List<UserInfo>> entry:server_id_to_user_map.entrySet())
        {
            GroupPushMessage(entry.getValue(),Msg.getSenderInfo(),Msg.getMsg(),entry.getKey(),Msg.getReceiveResult());
        }
        for(Map.Entry<Integer,List<UserInfo>> entry:self_server_id_to_user_map.entrySet())
        {
            GroupPushMessage(entry.getValue(),Msg.getSenderInfo(),Msg.getMsg(),entry.getKey(),false);
        }

        if (Msg.getReceiveResult() && !offlineUserInfo.isEmpty()) {
            // 构造离线结果，回推给业务层
            // 群聊回推 IMListenerType.GROUP_MESSAGE
            // 私聊回推 IMListenerType.PRIVATE_MESSAGE
        }
    }

    private <T> void GroupPushMessage(List<UserInfo> onlineUserInfo,UserInfo senderInfo,T data,Integer server_id,boolean receiveResult)
    {
        BatchReceiveMessageInfo<T> messageInfo = new BatchReceiveMessageInfo<>();
        messageInfo.setSenderId(senderInfo.getUserId());
        messageInfo.setMessage(data);
        messageInfo.setReceiveUsers(onlineUserInfo);
        messageInfo.setReceiveResult(receiveResult);
        redisTemplate.opsForList().rightPush(String.join(":",RedisString.SERVER_ID_GROUP_RECEIVEMESSAGEINFO,server_id.toString()),messageInfo);
    }


    private void oflineMessageSender()
    {

    }
}


