package com.cxk06602.underlying;

import com.cxk06602.interface_.Handleable;
import com.cxk06602.interface_.Manage;
import com.cxk06602.interface_.OtherRunnable;
import com.cxk06602.model.ConnectionJoinerThread;
import com.cxk06602.model.Message;
import com.cxk06602.model.MessageHandlingThread;

import javax.swing.text.html.MinimalHTMLWriter;
import java.io.IOException;
import java.net.ServerSocket;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/**
 * @apiNote 管理非队员接收的线程
 */
public class OtherThreadManage implements Manage {
    ///服务器接口，唯一new的地点
    private ServerSocket serverSocket = null;
    ///线程存储集合。未来优化考虑固定线程id来增加查找效率，此时用ArrayList存储
    private HashMap<Integer, OtherRunnable> threads = new HashMap<>();
    ///id管理
    private IdentityManage identityManage;

    /**
     * @apiNote 设定指定端口的构造器
     * @param port 端口号
     */
    public OtherThreadManage(int port, SocketThreadManage socketThreadManage, IdentityManage identityManage, MessageManage messageManage){
        int id;
        this.identityManage = identityManage;
        //依次添加加入者和所有者的其他线程
        id = identityManage.add();
        MessageHandlingThread messageHandlingThread = new MessageHandlingThread(messageManage, id);
        add(id, messageHandlingThread);
        //依次启动加入者的其他线程
        messageHandlingThread.start();

        //使用端口负数来判断是否是加入者
        if(port < 0)return;

        //依次添加所有者的其他线程
        try {
            serverSocket = new ServerSocket(port);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        //依次创建所有者的其他线程
        id = identityManage.add();
        ConnectionJoinerThread connectionJoinerThread = new ConnectionJoinerThread(socketThreadManage, serverSocket, id);
        add(id, connectionJoinerThread);

        //最后依次启动所有者的线程
        connectionJoinerThread.start();
    }

    /**
     * @apiNote 设定随机端口的构造器
     */
    public OtherThreadManage(SocketThreadManage socketThreadManage, IdentityManage identityManage, MessageManage messageManage){
        this(0, socketThreadManage, identityManage, messageManage);
    }

    /**
     * 添加非队员接收的线程
     *
     * @param id 线程id
     * @param otherRunnable 添加并启动的线程
     */
    public void add(int id, OtherRunnable otherRunnable){
        threads.put(id, otherRunnable);
    }

    /**
     * @apiNote 关闭指定线程
     * @param id 移除并关闭指定的线程ID
     */
    public void remove(int id){
        threads.get(id).close();
    }

    /**
     * @apiNote 关闭所有线程
     */
    public void removeAll(){
        Set<Integer> set = new HashSet<>(threads.keySet());
        set.forEach(this::remove);
    }

    /**
     * @apiNote 遍历线程查找MessageHandlingThread类的实例，然后调用里面的设置方法传入
     * @param handling 用户自己的消息处理逻辑
     */
    public void setMessageHandling(Handleable handling){
        MessageHandlingThread messageHandlingThread = null;
        for (OtherRunnable value : threads.values()) {
            if(value instanceof MessageHandlingThread)messageHandlingThread = (MessageHandlingThread) value;
        }
        //必须找到，没找到说明有问题
        if(messageHandlingThread == null)throw new RuntimeException("Not found instance of MessageHandlingThread");
        messageHandlingThread.setUserHandleable(handling);
    }

    /**
     * @apiNote 遍历线程查找MessageHandlingThread类的实例，然后添加消息处理逻辑
     * @param handling 高层类（非用户，也就是...model.Message）消息处理逻辑
     */
    public void addMessageStrategy(int messageSendCode, Handleable handling){
        MessageHandlingThread messageHandlingThread = null;
        for (OtherRunnable value : threads.values()) {
            if(value instanceof MessageHandlingThread)messageHandlingThread = (MessageHandlingThread) value;
        }
        //必须找到，没找到说明有问题
        if(messageHandlingThread == null)throw new RuntimeException("Not found instance of MessageHandlingThread");
        messageHandlingThread.putMessagingStrategy(messageSendCode, handling);
    }

    public int getLocalPort(){
        return serverSocket.getLocalPort();
    }
}
