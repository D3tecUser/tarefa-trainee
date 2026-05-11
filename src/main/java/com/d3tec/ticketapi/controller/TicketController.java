package com.d3tec.ticketapi.controller;

import com.d3tec.ticketapi.model.Ticket;
import com.d3tec.ticketapi.repository.TicketRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    private final TicketRepository ticketRepository;

    public TicketController(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @PostMapping
    public Ticket create(@RequestBody Ticket ticket) {
        if (ticket.getCreatedAt() == null) {
            ticket.setCreatedAt(LocalDateTime.now());
        }
        return ticketRepository.save(ticket);
    }

    @GetMapping
    public List<Ticket> findAll() {
        return ticketRepository.findAll();
    }

    @GetMapping("/{id}")
    public Ticket findById(@PathVariable Long id) {
        return ticketRepository.findById(id).get();
    }

    @PatchMapping("/{id}/start")
    public Ticket start(@PathVariable Long id) {
        Ticket ticket = ticketRepository.findById(id).get();
        ticket.setStatus("IN_PROGRESS");
        return ticketRepository.save(ticket);
    }

    @PatchMapping("/{id}/finish")
    public Ticket finish(@PathVariable Long id) {
        Ticket ticket = ticketRepository.findById(id).get();
        ticket.setStatus("DONE");
        return ticketRepository.save(ticket);
    }

    @PatchMapping("/{id}/cancel")
    public Ticket cancel(@PathVariable Long id) {
        Ticket ticket = ticketRepository.findById(id).get();
        ticket.setStatus("CANCELED");
        return ticketRepository.save(ticket);
    }

    @DeleteMapping("/{id}")
    public Ticket delete(@PathVariable Long id) {
        Ticket ticket = ticketRepository.findById(id).get();
        ticketRepository.delete(ticket);
        return ticket;
    }
}
