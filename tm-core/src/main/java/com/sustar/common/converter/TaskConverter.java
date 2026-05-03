package com.sustar.common.converter;

import com.sustar.bo.TaskBO;
import com.sustar.dto.TaskDTO;

import com.sustar.entity.TaskPO;
import com.sustar.vo.TaskVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring") // 集成 Spring，直接 @Autowired 注入
public interface TaskConverter {

    // 单例获取（不使用 Spring 时用这个）
    TaskConverter INSTANCE = Mappers.getMapper(TaskConverter.class);

    // ==================== DTO ↔ BO ====================
    TaskBO dtoToBo(TaskDTO dto);

    TaskDTO boToDto(TaskBO bo);

    // ==================== BO ↔ PO ====================
    @Mapping(source = "createdAt", target = "createTime")
    @Mapping(source = "updatedAt", target = "updateTime")
    @Mapping(target = "completed", expression = "java(bo.getCompleted() ? 1 : 0)")
    TaskPO boToPo(TaskBO bo);

    @Mapping(source = "createTime", target = "createdAt")
    @Mapping(source = "updateTime", target = "updatedAt")
    @Mapping(target = "completed", expression = "java(po.getCompleted() == 1)")
    TaskBO poToBo(TaskPO po);

    // 列表转换（自动批量映射）
    List<TaskBO> poListToBoList(List<TaskPO> poList);

    // ==================== BO → VO ====================
    @Mapping(source = "createdAt", target = "createTime")
    @Mapping(target = "completedDesc", expression = "java(bo.getCompleted() ? \"Completed\" : \"Not Completed\")")
    TaskVO boToVo(TaskBO bo);

    List<TaskVO> boListToVoList(List<TaskBO> boList);
}