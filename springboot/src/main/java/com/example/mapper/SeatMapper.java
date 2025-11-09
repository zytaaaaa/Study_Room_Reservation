package com.example.mapper;

import com.example.entity.Seat;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 操作seat相关数据接口
*/
public interface SeatMapper {

    /**
      * 新增
    */
    int insert(Seat seat);

    /**
      * 删除
    */
    int deleteById(Integer id);

    /**
      * 修改
    */
    int updateById(Seat seat);

    /**
      * 根据ID查询
    */
    Seat selectById(Integer id);

    /**
      * 查询所有
    */
    List<Seat> selectAll(Seat seat);

    @Select("select * from seat where type_id = #{id} and status = 'free'")
    List<Seat> selectByTypeId(Integer id);
    /*@Select("select type_id from room where id = #{id}")
    Integer selectByTypeId(Integer id);*/
}