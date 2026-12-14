package com.example.agendadortarefas.business.mapper;


import com.example.agendadortarefas.Infrastructure.entity.TarefasEntity;
import com.example.agendadortarefas.business.dto.TarefasDTORecords;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TarefasConverter {

    @Mapping(source = "id", target = "id")
    TarefasEntity paraTarefasEntity(TarefasDTORecords dto);

    TarefasDTORecords paraTarefasDTORecords(TarefasEntity entity);

    List<TarefasEntity> paraListaTarefasEntity(List<TarefasDTORecords> dtos);

    List<TarefasDTORecords> paraListaTarefasDTORecords(List<TarefasEntity> entities);
}
