package com.cxk06602.model;

import com.cxk06602.interface_.OtherRunnable;
import com.cxk06602.underlying.SocketThreadManage;

import javax.swing.plaf.synth.SynthRadioButtonMenuItemUI;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;

/**
 * @apiNote 成员加入监听线程
 */
public class ConnectionJoinerThread extends Thread implements OtherRunnable {
    ///引用，不在这里new，接收链接
    private ServerSocket serverSocket;
    ///引用，不在这里new，添加链接成功的套接字
    private SocketThreadManage socketThreadManage;
    ///线程ID
    private final int id;
    ///线程是否继续循环
    private boolean loop = true;

    public ConnectionJoinerThread(SocketThreadManage socketThreadManage, ServerSocket serverSocket, int id) {
        this.socketThreadManage = socketThreadManage;
        this.serverSocket = serverSocket;
        this.id = id;
    }

    /**
     * @apiNote 监听主逻辑
     */
    @Override
    public void run() {
        try{
            while(loop){
                Socket accept = serverSocket.accept();
                socketThreadManage.add(accept);
            }
        }catch (IOException e){
            if("Socket closed".equals(e.getMessage())){
                return;
            }
            throw new RuntimeException(e);
        }finally {
            try {
                serverSocket.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void setLoop(boolean loop) {
        this.loop = loop;
    }

    @Override
    public void close() {
        setLoop(false);
        try {
            serverSocket.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
