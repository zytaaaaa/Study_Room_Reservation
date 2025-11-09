package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.common.enums.OrdersEnum;
import com.example.common.enums.SeatEnum;
import com.example.entity.Checkin;
import com.example.entity.Orders;
import com.example.entity.Seat;
import com.example.entity.Type;
import com.example.exception.CustomException;
import com.example.mapper.CheckinMapper;
import com.example.mapper.OrdersMapper;
import com.example.mapper.SeatMapper;
import com.example.mapper.TypeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * 公告信息表业务处理
 **/
@Service
public class CheckinService {


    @Resource
    private CheckinMapper checkinMapper;
    @Resource
    private TypeMapper typeMapper;
    @Resource
    private OrdersMapper ordersMapper;
    @Resource
    private SeatMapper seatMapper;



    /**
     * 新增
     */

    public void add(Checkin checkin) {
        String orderId = checkin.getOrderId();
        Orders orders = ordersMapper.selectByOrderId(orderId);
        checkin.setUserId(orders.getUserId());
        checkin.setSpaceId(orders.getSpaceId());
        checkin.setTypeId(orders.getTypeId());
        checkinMapper.insert(checkin);

        //1.Variable occupancy
        Seat seat = seatMapper.selectById(checkin.getSeatId());
        seat.setStatus(SeatEnum.STATUS_NO.status);
        seatMapper.updateById(seat);
        //2. remain-1
        Type type = typeMapper.selectById(seat.getTypeId());
        type.setNum(type.getNum() - 1);
        typeMapper.updateById(type);
        //3. order status change
        orders.setStatus(OrdersEnum.STATUS_IN.status);
        ordersMapper.updateById(orders);

    }


    /**
     * 删除
     */
    public void deleteById(Integer id) {
        checkinMapper.deleteById(id);
    }

    /**
     * 批量删除
     */
    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            checkinMapper.deleteById(id);
        }
    }

    /**
     * 修改
     */
    public void updateById(Checkin checkin) {
        checkinMapper.updateById(checkin);
    }

    /**
     * 根据ID查询
     */
    public Checkin selectById(Integer id) {
        return checkinMapper.selectById(id);
    }

    /**
     * 查询所有
     */
    public List<Checkin> selectAll(Checkin checkin) {
        return checkinMapper.selectAll(checkin);
    }

    /**
     * 分页查询
     */
    public PageInfo<Checkin> selectPage(Checkin checkin, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Checkin> list = checkinMapper.selectAll(checkin);
        return PageInfo.of(list);
    }

    public List<Checkin> selectByUserId(Integer id) {
        Checkin checkin = new Checkin();
        checkin.setUserId(id);
        return checkinMapper.selectAll(checkin);
    }

    public void exit(Integer id) {
        Checkin checkin = checkinMapper.selectById(id);
        checkin.setOutTime(DateUtil.now());
        checkinMapper.updateById(checkin);

        //1. zhuangtaihuanyuan
        Seat seat = seatMapper.selectById(checkin.getSeatId());
        seat.setStatus(SeatEnum.STATUS_OK.status);
        seatMapper.updateById(seat);
        //2. shengyushulianghuanyuan
        Type type = typeMapper.selectById(checkin.getTypeId());
        type.setNum(type.getNum() + 1);
        typeMapper.updateById(type);
        //3. orders status
        Orders orders = ordersMapper.selectByOrderId(checkin.getOrderId());
        orders.setStatus(OrdersEnum.STATUS_OUT.status);
        ordersMapper.updateById(orders);
    }
}