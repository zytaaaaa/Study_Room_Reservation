package com.example.mapper;

import com.example.entity.Space;
import com.example.entity.Type;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 操作space相关数据接口
*/
public interface SpaceMapper {

    /**
      * 新增
    */
    int insert(Space space);

    /**
      * 删除
    */
    int deleteById(Integer id);

    /**
      * 修改
    */
    int updateById(Space space);

    /**
      * 根据ID查询
    */

    Space selectById(Integer id);

    /**
      * 查询所有
    */
    List<Space> selectAll(Space space);


    List<Type> selectByTypeId(Integer spaceId);
}