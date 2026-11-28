package com.cxk06602.model;

import com.cxk06602.underlying.IdentityManage;
import com.cxk06602.underlying.MessageManage;

import com.cxk06602.interface_.Message;
import com.cxk06602.underlying.SocketThreadManage;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * @apiNote 通讯线程。监听消息的传送，监听到后添加到消息阻塞队列
 */
public class SocketThread extends Thread{
    ///消息管理的引用，不要在这里new并赋值
    private MessageManage messageManage;
    ///管理此类的类
    SocketThreadManage socketThreadManage;
    ///线程id管理线程
    private IdentityManage identityManage;
    ///输出流，通过socket和构造器提前获取好
    private ObjectOutputStream output;
    ///输入流，通过socket和构造器提前获取好
    private ObjectInputStream input;
    ///该线程分配到的ID
    private final int id;
    ///是否继续循环
    private boolean loop = true;

    ///需要通过传参对字段进行初始化
    public SocketThread(MessageManage messageManage, ObjectOutputStream output, ObjectInputStream input, SocketThreadManage socketThreadManage, IdentityManage identityManage, int id) {
        this.messageManage = messageManage;
        this.output = output;
        this.input = input;
        this.socketThreadManage = socketThreadManage;
        this.identityManage = identityManage;
        this.id = id;
    }
    ///核心通讯逻辑
//    @SuppressWarnings({"all"})
    @Override
    public void run() {
        try {
            while(loop){
                Message message = (Message) input.readObject();

                if(message instanceof com.cxk06602.model.Message<?>)
                    ((com.cxk06602.model.Message<?>) message).setFromThreadId(id);
                messageManage.add(message);
            }
        }catch (IOException | ClassNotFoundException e){
            if("Socket closed".equals(e.getMessage()) || e instanceof EOFException){
                return;
            }
            if("Connection reset".equals(e.getMessage())){
                socketThreadManage.remove(id);
                identityManage.remove(id);
                messageManage.add(new com.cxk06602.model.Message<>(com.cxk06602.model.Message.DISBAND_TEAM_CODE, 0, null));
                return;
            }
            throw new RuntimeException(e);
        }finally {
            close();
        }
    }

    public void setLoop(boolean loop) {
        this.loop = loop;
    }

    public void sendMessage(Message message){
        try {
            output.writeObject(message);
            output.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 关闭通信IO
     */
    public void close(){
        setLoop(false);
        try {
            output.close();
            input.close();
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }
}
