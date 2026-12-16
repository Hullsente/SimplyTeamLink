package com.cxk06602.model;

import com.cxk06602.interface_.Handleable;
import com.cxk06602.interface_.OtherRunnable;
import com.cxk06602.underlying.MessageManage;

import java.util.HashMap;

/**
 * @apiNote 消息处理线程。一直监听消息阻塞队列
 */
public class MessageHandlingThread extends Thread implements OtherRunnable {
    ///消息管理的引用，不要在这里new并赋值
    private MessageManage messageManage;
    ///策略模式。泛型的Integer存的是...model.Message的发送代码（sendCode），Handleable是对应的策略。使用时会先判断是否是...model.Message类的实例
    private HashMap<Integer, Handleable> messagingStrategy = new HashMap<>();
    ///用户的处理实例。创建时需要被赋值
    private Handleable userHandleable = null;
    ///循环设置
    private boolean loop = true;
    ///线程id
    private final int id;

    public MessageHandlingThread(MessageManage messageManage, int id) {
        this.messageManage = messageManage;
        this.id = id;
    }

    public void putMessagingStrategy(int messageSendCode, Handleable handleable){
        messagingStrategy.put(messageSendCode, handleable);
    }

    @Override
    public void run() {
        //循环监听MessageManage下的messages，接收到消息后先看看是不是model.Message类的实例，如果是就多走上面的策略模式，最后都必须走自定义
        while(loop){
            com.cxk06602.interface_.Message message = messageManage.get();
            if(message instanceof Message<?>){
                Message<?> msg = (Message<?>) message;
                int sendCode = msg.getSendCode();
                Handleable handleable = messagingStrategy.getOrDefault(sendCode, null);
                if(handleable != null)handleable.handle(msg);
            }
            if(userHandleable == null){
                continue;
            }
            userHandleable.handle(message);
        }
    }

    public void setLoop(boolean setLoop){
        this.loop = setLoop;
    }

    /**
     * @apiNote 设置用户处理。应该是从其他线程实例的hashmap遍历找到的此类的实例
     */
    public void setUserHandleable(Handleable userHandleable){
        this.userHandleable = userHandleable;
    }

    @Override
    public void close() {
        setLoop(false);
        messageManage.add(new Message<>(Message.NULL_CODE, Message.NULL_CODE, null));//让阻塞进行
        userHandleable = null;
        messagingStrategy.clear();
        messagingStrategy = null;
    }
}
