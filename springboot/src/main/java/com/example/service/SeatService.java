package com.example.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.example.common.enums.SeatEnum;
import com.example.entity.*;
import com.example.mapper.OrdersMapper;
import com.example.mapper.SeatMapper;
import com.example.mapper.SpaceMapper;
import com.example.mapper.TypeMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 公告信息表业务处理
 **/
@Service
public class SeatService {

    @Resource
    private SeatMapper seatMapper;
    @Resource
    private TypeMapper typeMapper;
    @Resource
    private SpaceMapper spaceMapper;
    @Resource
    private OrdersMapper ordersMapper;



    /**
     * 新增
     */
    public void add(Seat seat) {

        seat.setStatus(SeatEnum.STATUS_OK.status);
        // 关联座位与所在区域
        Space space = spaceMapper.selectById(seat.getSpaceId());
        if (space != null) {
            seat.setSpace(space);
        }

        seatMapper.insert(seat);
        //剩余座位数
        Type type = typeMapper.selectById(seat.getTypeId());
        if (ObjectUtil.isNotEmpty(type)) {
            type.setNum(type.getNum() + 1);
            typeMapper.updateById(type);
        }
    }

    /**
     * 删除
     */
    public void deleteById(Integer id) {
        Seat seat =  seatMapper.selectById(id);
        Integer typeid = seat.getTypeId();
        Type type = typeMapper.selectById(typeid);
        if(ObjectUtil.isNotEmpty(type)){
            if(type.getNum() >=1){
                type.setNum(type.getNum()-1);
                typeMapper.updateById(type);
            }else{
                type.setNum(0);
                typeMapper.updateById(type);
            }
        }
        seatMapper.deleteById(id);
    }

    /**
     * 批量删除
     */
    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            seatMapper.deleteById(id);
        }
    }

    /**
     * 修改
     */
    public void updateById(Seat seat) {
        seatMapper.updateById(seat);
    }

    /**
     * 根据ID查询
     */
    public Seat selectById(Integer id) {
        return seatMapper.selectById(id);
    }

    /**
     * 查询所有
     */
    public List<Seat> selectAll(Seat seat) {
        return seatMapper.selectAll(seat);
    }


    /**
     * 分页查询
     */
    public PageInfo<Seat> selectPage(Seat seat, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Seat> list = seatMapper.selectAll(seat);
        return PageInfo.of(list);
    }

    public List<Seat> selectByTypeId(String orderId) {
        Orders orders = ordersMapper.selectByOrderId(orderId);
        return  seatMapper.selectByTypeId(orders.getTypeId());
    }
}