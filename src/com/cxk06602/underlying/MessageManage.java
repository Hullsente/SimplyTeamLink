package com.cxk06602.underlying;

import com.cxk06602.interface_.Manage;
import com.cxk06602.interface_.Message;

import java.util.concurrent.LinkedBlockingQueue;

/**
 * @apiNote 消息管理类
 */
public class MessageManage implements Manage {
    ///线程存储集合，没有消息时是阻塞的
    private LinkedBlockingQueue<Message> messages = new LinkedBlockingQueue<>();

    /**
     * @apiNote 添加消息
     * @param message 想要添加的消息
     */
    public void add(Message message) {
        try {
            messages.put(message);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * @apiNote 删除所有消息
     */
    public void removeAll() {
        messages.clear();
        messages = null;
    }

    /**
     *
     * @return 获取当前的栈顶信息
     */
    public Message get(){
        Message message = null;
        try {
            message = messages.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return message;
    }
}
