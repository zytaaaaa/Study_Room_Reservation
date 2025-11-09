package com.example.mapper;

import com.example.entity.Type;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 操作 type相关数据接口
*/
public interface TypeMapper {

    /**
      * 新增
    */
    int insert(Type Type);

    /**
      * 删除
    */
    int deleteById(Integer id);

    /**
      * 修改
    */
    int updateById(Type type);

    /**
      * 根据ID查询
    */
    Type selectById(Integer id);

    /**
      * 查询所有
    */
    List<Type> selectAll(Type type);

    @Select("select a.* from type a   where a.space_id = #{spaceId} ")
    List<Type> selectBySpaceId(Integer spaceId);
}