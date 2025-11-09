package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.Account;
import com.example.entity.Space;
import com.example.entity.Type;
import com.example.mapper.SpaceMapper;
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
public class SpaceService {

    @Resource
    private SpaceMapper spaceMapper;

    /**
     * 新增
     */
    public void add(Space space) {

        Account currentUser = TokenUtils.getCurrentUser();

        spaceMapper.insert(space);
    }

    /**
     * 删除
     */
    public void deleteById(Integer id) {
        spaceMapper.deleteById(id);
    }

    /**
     * 批量删除
     */
    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            spaceMapper.deleteById(id);
        }
    }

    /**
     * 修改
     */
    public void updateById(Space space) {
        spaceMapper.updateById(space);
    }

    /**
     * 根据ID查询
     */
    public Space selectById(Integer id) {
        return spaceMapper.selectById(id);
    }

    /**
     * 查询所有
     */
    public List<Space> selectAll() {
        return spaceMapper.selectAll(new Space());
    }

    /*public List<Type> selectByTypeId(Integer typeId) {
        return spaceMapper.selectByTypeId(typeId);
    }*/

    /**
     * 分页查询
     */
    public PageInfo<Space> selectPage(Space space, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Space> list = spaceMapper.selectAll(space);
        return PageInfo.of(list);
    }

}