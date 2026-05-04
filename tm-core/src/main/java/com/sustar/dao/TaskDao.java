package com.sustar.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sustar.entity.TaskPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 任务数据访问层接口
 * 继承 MyBatis-Plus 的 BaseMapper，提供基础 CRUD 操作
 */
@Mapper
public interface TaskDao extends BaseMapper<TaskPO> {
    
    /**
     * 根据关键词搜索任务
     * @param keyword 搜索关键词
     * @return 匹配的任务列表
     */
    List<TaskPO> searchByTitle(@Param("keyword") String keyword);
}
