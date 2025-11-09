package com.example.controller;

import com.example.common.Result;
import com.example.entity.Space;
import com.example.entity.Type;
import com.example.service.SpaceService;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 公告信息表前端操作接口
 **/
@RestController
@RequestMapping("/space")
public class SpaceController {

    @Resource
    private SpaceService spaceService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody Space space) {
        spaceService.add(space);
        return Result.success();
    }

    /**
     * 删除
     */
    @DeleteMapping("/delete/{id}")
    public Result deleteById(@PathVariable Integer id) {
        spaceService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        spaceService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result updateById(@RequestBody Space space) {
        spaceService.updateById(space);
        return Result.success();
    }

    /**
     * 根据ID查询
     */
    @GetMapping("/selectById")
    public Result selectById(@RequestParam Integer id) {
        Space space = spaceService.selectById(id);
        return Result.success(space);
    }

    /*@GetMapping("/selectByTypeId")
    public Result selectBySpaceId(@RequestParam Integer id) {
        List<Type> list = spaceService.selectByTypeId(id);
        return Result.success(list);
    }*/

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll() {
        List<Space> list = spaceService.selectAll();
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(Space space,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<Space> page = spaceService.selectPage(space, pageNum, pageSize);
        return Result.success(page);
    }

}