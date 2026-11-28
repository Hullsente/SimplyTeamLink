package com.cxk06602.underlying;

import com.cxk06602.interface_.Manage;

import java.util.HashSet;

/**
 * @apiNote 线程id管理类。具有唯一性，无论是否为通讯线程
 */
public class IdentityManage implements Manage {
    ///维护已经使用存在的成员接收消息线程id。注意：ID在model层下的线程实例永恒唯一
    private HashSet<Integer> identities = new HashSet<>();
    ///将要分配的ID
    private int assignNum = 100;

    /**
     * @apiNote 添加指定id
     * @param id 添加的指定id
     * @return 是否成功
     */
    public boolean add(int id){
        return true;
    }

    /**
     * @apiNote 添加ID（从10开始依次递增，溢出后不受影响，也就是最多2的32次方个）
     * @return 获取到的ID
     */
    public int add(){
        int setNum = getId();
        identities.add(setNum);
        return setNum;
    }

    /**
     * @apiNote 移除id
     * @param id 移除的id
     * @return 是否成功
     */
    public boolean remove(int id){
        if(!identities.contains(id))return false;
        identities.remove(id);
        return true;
    }

    /**
     * @apiNote 移除所有id
     * @return 是否成功
     */
    public boolean removeAll(){
        identities.clear();
        identities = null;  //help G1
        return true;
    }

    /**
     * @apiNote 是否包含这个id
     * @param id 获取的id
     * @return 是否包含
     */
    public boolean contain(int id){
        return identities.contains(id);
    }


    /**
     * @apiNote 获得可用ID
     * @return 返回可用的ID，注意返回的是可用而不是当前
     */
    private int getId(){
        while(contain(assignNum)){
            ++assignNum;
        }
        return assignNum++;
    }
}
