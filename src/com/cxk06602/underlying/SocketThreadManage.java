package com.cxk06602.underlying;

import com.cxk06602.interface_.Manage;
import com.cxk06602.interface_.Message;
import com.cxk06602.model.SocketThread;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/**
 * @apiNote 通讯线程管理类。只负责加入者的通信
 */
public class SocketThreadManage implements Manage {
    ///套接字管理集合，用于队员链接
    private HashMap<Integer, SocketThread> sockets = new HashMap<>();
    ///消息通信管理
    private MessageManage messageManage;
    ///id管理
    private IdentityManage identityManage;

    public SocketThreadManage(MessageManage messageManage, IdentityManage identityManage) {
        this.messageManage = messageManage;
        this.identityManage = identityManage;
    }

    /**
     * @apiNote 成员通讯线程添加
     * @param socket 添加的线程的套接字
     */
    public void add(Socket socket){
        try {
            int threadId = identityManage.add();
            SocketThread socketThread = new SocketThread(messageManage, new ObjectOutputStream(socket.getOutputStream()), new ObjectInputStream(socket.getInputStream()),this, identityManage,threadId);
            sockets.put(threadId, socketThread);

            socketThread.start();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * @apiNote 移除指定线程
     * @param thread 线程
     */
    public void remove(Thread thread){

    }

    /**
     * @apiNote 依靠id移除指定线程
     * @param id 想要溢出的线程id
     */
    public void remove(int id){
        if(!sockets.containsKey(id))return;
        sockets.get(id).close();
        sockets.remove(id);
    }

    /**
     * @apiNote 删除所有线程
     */
    public void removeAll(){
        //注意：只断开链接，其他的消息这里不负责
        Set<Integer> set = new HashSet<>(sockets.keySet());
        set.forEach(this::remove);
    }

    /**
     * @apiNote 获取线程，默认获取线程id为0
     * @return 获取到的线程
     */
    public Thread get(){
        return null;
    }

    /**
     * @apiNote 获取指定线程id的线程
     * @param id 想要查询的线程id
     * @return 获取查询到的线程
     */
    public Thread get(int id){
        return null;
    }

    /**
     * @apiNote 发送消息给指定人
     * @param message 发送的消息实例
     * @param id 发送的线程id
     */
    public void sendMessage(Message message, int id){
        sockets.get(id).sendMessage(message);
    }

    /**
     * @apiNote 发送消息给所有人（对于加入者来说，只有自己与房主的一个通信线程）
     * @param message 发送消息的实例
     */
    public void sendMessage(Message message){
        for (int id : sockets.keySet()) {
            sendMessage(message, id);
        }
    }

    public Set<Integer> getAllConnectionId(){
        return new HashSet<>(sockets.keySet());
    }
}
