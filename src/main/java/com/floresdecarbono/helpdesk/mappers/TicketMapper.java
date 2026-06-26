package com.floresdecarbono.helpdesk.mappers;

import com.floresdecarbono.helpdesk.models.Ticket;
import com.floresdecarbono.helpdesk.models.dtos.TicketRequestDTO;
import com.floresdecarbono.helpdesk.models.dtos.TicketResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface TicketMapper {

    TicketMapper INSTANCE = Mappers.getMapper(TicketMapper.class);


//    @Mapping(source = "categoriaId", target = "categoria")
//    Ticket ticketRequestDTOToTicket(TicketRequestDTO request);

    @Mappings({
            @Mapping(source = "status", target = "statusName"),
            @Mapping(source = "prioridade", target = "prioridadeName")
    })
    TicketResponseDTO ticketToTicketResponseDTO(Ticket ticket);

    @Mappings({
            @Mapping(source = "status", target = "statusName"),
            @Mapping(source = "prioridade", target = "prioridadeName")
    })
    List<TicketResponseDTO> ticketListToTicketResponseDTOList(List<Ticket> list);

}
