package com.cxk06602.interface_;

/**
 * @apiNote 可处理的。应用于消息的处理
 */
public interface Handleable {
    /**
     * 对接收到的消息进行处理
     * @param message 接收到的消息
     */
    void handle(Message message);
}
