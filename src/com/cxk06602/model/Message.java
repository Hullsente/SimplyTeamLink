package com.cxk06602.model;

import java.io.Serializable;

/**
 * @apiNote 内部调用封装功能的Message。其他逻辑请实现interface_包下的Message。考虑到安全性不可继承。不推荐使用此类而是使用Message进行额外逻辑处理
 * @param <E> 传入的类的类型
 */
public final class Message<E> implements Serializable, com.cxk06602.interface_.Message {
    ///空代码
    public static final int NULL_CODE = 0;
    ///解散队伍代码
    public static final int DISBAND_TEAM_CODE = 1;
    ///离开队伍代码
    public static final int LEAVE_TEAM_CODE = 2;
    ///被房主断开链接
    public static final int DISCONNECTED_CODE = 3;


    ///发送代码
    private int sendCode = NULL_CODE;
    ///接受代码
    private int receiveCode = NULL_CODE;
    ///内容
    private E content = null;
    ///来自的线程id
    private int fromThreadId = 0;


    public Message(){
    }

    /**
     * @apiNote 构造器
     * @param sendCode 发送代码
     * @param receiveCode 接收代码
     * @param content 通讯内容
     */
    public Message(int sendCode, int receiveCode, E content) {
        this.sendCode = sendCode;
        this.receiveCode = receiveCode;
        this.content = content;
    }

    public int getSendCode() {
        return sendCode;
    }

    public void setSendCode(int sendCode) {
        this.sendCode = sendCode;
    }

    public int getReceiveCode() {
        return receiveCode;
    }

    public void setReceiveCode(int receiveCode) {
        this.receiveCode = receiveCode;
    }

    public E getContent() {
        return content;
    }

    public void setContent(E content) {
        this.content = content;
    }

    public int getFromThreadId() {
        return fromThreadId;
    }

    public void setFromThreadId(int fromThreadId) {
        this.fromThreadId = fromThreadId;
    }
}
