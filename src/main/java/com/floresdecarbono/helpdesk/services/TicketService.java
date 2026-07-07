package com.floresdecarbono.helpdesk.services;

import com.floresdecarbono.helpdesk.mappers.TicketMapper;
import com.floresdecarbono.helpdesk.models.AuditLog;
import com.floresdecarbono.helpdesk.models.Categoria;
import com.floresdecarbono.helpdesk.models.Ticket;
import com.floresdecarbono.helpdesk.models.Usuario;
import com.floresdecarbono.helpdesk.models.dtos.TicketRequestDTO;
import com.floresdecarbono.helpdesk.models.dtos.TicketResponseDTO;
import com.floresdecarbono.helpdesk.models.enums.Cargo;
import com.floresdecarbono.helpdesk.models.enums.TicketPrioridade;
import com.floresdecarbono.helpdesk.models.enums.TicketStatus;
import com.floresdecarbono.helpdesk.repositories.AuditLogRepository;
import com.floresdecarbono.helpdesk.repositories.TicketRepository;
import com.floresdecarbono.helpdesk.repositories.UsuarioRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;
import java.util.List;
import java.util.Objects;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final UsuarioRepository usuarioRepository;
    private final AuditLogRepository auditLogRepository;

    private final CategoriaService categoriaService;

    public TicketService(TicketRepository repository, UsuarioRepository usuarioRepository, AuditLogRepository auditLogRepository, CategoriaService categoriaService) {
        this.ticketRepository = repository;
        this.usuarioRepository = usuarioRepository;
        this.auditLogRepository = auditLogRepository;
        this.categoriaService = categoriaService;
    }

    public List<TicketResponseDTO> index() {
        return TicketMapper.INSTANCE.ticketListToTicketResponseDTOList(ticketRepository.findAll());
    }

    public TicketResponseDTO findOne(Long id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Ticket de ID " + id + " não existe."));

        return TicketMapper.INSTANCE
                .ticketToTicketResponseDTO(ticket);
    }

    public List<TicketResponseDTO> findByStatus(String status) {
        TicketStatus enumStatus = TicketStatus.setValue(status);

        return TicketMapper.INSTANCE
                .ticketListToTicketResponseDTOList(ticketRepository.findByStatus(enumStatus));
    }

    public List<TicketResponseDTO> findByPrioridade(String prioridade) {
        TicketPrioridade enumPrioridade = TicketPrioridade.setValue(prioridade);

        return TicketMapper.INSTANCE
                .ticketListToTicketResponseDTOList(ticketRepository.findByPrioridade(enumPrioridade));
    }

    public List<TicketResponseDTO> findBySolicitante(Long id) {
        Usuario solicitante = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não existe."));

        return TicketMapper.INSTANCE
                .ticketListToTicketResponseDTOList(ticketRepository.findBySolicitante(solicitante));
    }

    public List<TicketResponseDTO> findByAtendente(Long id) {
        Usuario atendente = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não existe."));

        return TicketMapper.INSTANCE
                .ticketListToTicketResponseDTOList(ticketRepository.findByAtendente(atendente));
    }

    public TicketResponseDTO abrirTicket(TicketRequestDTO ticketRequestDTO) {
        Usuario autenticado = UsuarioService.getAutenticado();
        System.out.println("ID do usuário: " + autenticado.getId() + ", cargo: " + autenticado.getRole());

        if (UsuarioService.autenticadoHasHole(Cargo.SOLICITANTE)) {
            Ticket ticket = new Ticket(ticketRequestDTO.titulo(), ticketRequestDTO.descricao(), ticketRequestDTO.prioridade());
            Categoria cat = categoriaService.findOne(ticketRequestDTO.categoriaId());

            ticket.setCategoria(cat);
            ticket.setDeadline(cat);
            ticket.setSolicitante(autenticado);
            ticket = ticketRepository.save(ticket);

            AuditLog log = new AuditLog(
                    String.format("[SOLICITANTE] %s abriu o Ticket de ID %d", autenticado.getEmail(), ticket.getId()),
                    autenticado, ticket);
            auditLogRepository.save(log);

            return TicketMapper.INSTANCE
                    .ticketToTicketResponseDTO(ticket);
        }
        throw new IllegalArgumentException("Não é possível abrir um chamado sem um usuário autenticado.");
    }

    public TicketResponseDTO atenderTicket(Long id) {
        if (!UsuarioService.autenticadoHasHole(Cargo.ATENDENTE)) {
            return null;
        }

        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Ticket de ID " + id + " não existe."));
        ticket.setAtendente(UsuarioService.getAutenticado());
        ticket.setStatus(TicketStatus.EM_ATENDIMENTO);

        AuditLog log = new AuditLog(
                String.format("[ATENDENTE] %s iniciou o atendimento do Ticket de ID %d", UsuarioService.getAutenticado().getEmail(), ticket.getId()),
                UsuarioService.getAutenticado(), ticket);
        auditLogRepository.save(log);

        return TicketMapper.INSTANCE
                .ticketToTicketResponseDTO(ticketRepository.save(ticket));
    }

    public TicketResponseDTO atualizarStatus(Long id, String status) {
        if (!UsuarioService.autenticadoHasHole(Cargo.ATENDENTE)) {
            return null;
        }
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Ticket de ID " + id + " não existe."));
        ticket.setStatus(status);

        AuditLog log = new AuditLog(
                String.format("[ATENDENTE] %s atualizou o status do Ticket %d para %s", UsuarioService.getAutenticado().getEmail(), ticket.getId(), status),
                UsuarioService.getAutenticado(), ticket);
        auditLogRepository.save(log);

        return TicketMapper.INSTANCE
                .ticketToTicketResponseDTO(ticketRepository.save(ticket));
    }

    public TicketResponseDTO fecharTicket(Long id) {
        if (!UsuarioService.autenticadoHasHole(Cargo.ATENDENTE)) {
            return null;
        }

        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Ticket de ID " + id + " não existe."));
        ticket.setStatus(TicketStatus.RESOLVIDO);

        AuditLog log = new AuditLog(
                String.format("[ATENDENTE] %s fechou o Ticket %d", UsuarioService.getAutenticado().getEmail(), ticket.getId()),
                UsuarioService.getAutenticado(), ticket);
        auditLogRepository.save(log);

        return TicketMapper.INSTANCE
                .ticketToTicketResponseDTO(ticketRepository.save(ticket));
    }

    public TicketResponseDTO update(Ticket novoTicket) {
        if (!UsuarioService.autenticadoHasHole(Cargo.SOLICITANTE)) {
            return null;
        }

        if (!ticketRepository.existsById(novoTicket.getId())) {
            throw new IllegalArgumentException();
        }

        AuditLog log = new AuditLog(
                String.format("[SOLICITANTE] %s atualizou o Ticket %d", UsuarioService.getAutenticado().getEmail(), novoTicket.getId()),
                UsuarioService.getAutenticado(), novoTicket);
        auditLogRepository.save(log);

        return TicketMapper.INSTANCE
                .ticketToTicketResponseDTO(ticketRepository.save(novoTicket));
    }


    public void delete(Long id) throws AccessDeniedException {
        if (!UsuarioService.autenticadoHasHole(Cargo.SOLICITANTE)) {
            throw new AccessDeniedException("Permissão não concedida.");
        }

        if (ticketRepository.existsById(id)) ticketRepository.deleteById(id);
        else throw new IllegalArgumentException("Ticket de ID " + id + " não existe.");

        AuditLog log = new AuditLog(
                String.format("[SOLICITANTE] %s deletou o Ticket %d",UsuarioService.getAutenticado().getEmail(), id),
                UsuarioService.getAutenticado(), null);
        auditLogRepository.save(log);
    }


}
