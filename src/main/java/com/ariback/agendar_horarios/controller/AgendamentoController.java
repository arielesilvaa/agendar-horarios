package com.ariback.agendar_horarios.controller;

import com.ariback.agendar_horarios.infratructure.entity.Agendamento;
import com.ariback.agendar_horarios.service.AgendamentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/agendamentos")
@RequiredArgsConstructor
public class AgendamentoController {

    private final AgendamentoService agendamentoService;

    @PostMapping
    public ResponseEntity<Agendamento> salvarAgendamento(@RequestBody Agendamento agendamento) {
        return ResponseEntity.ok(agendamentoService.salvarAgendamento(agendamento));
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarAgendamento(@RequestBody Agendamento agendamento) {
        agendamentoService.deletarAgendamento(agendamento.getDataHoraAgendamento(), agendamento.getCliente());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{data}/{cliente}")
    public ResponseEntity<List<Agendamento>> buscarAgendamentoDia(@PathVariable LocalDate data, @PathVariable String cliente) {
        return ResponseEntity.ok(agendamentoService.buscarAgendamentosDias(data, cliente));
    }

    @PutMapping
    public ResponseEntity<Agendamento> alterarAgendamento(@RequestBody Agendamento agendamento) {
        return ResponseEntity.ok(agendamentoService.alterarAgendamento(agendamento, agendamento.getCliente(), agendamento.getDataHoraAgendamento()));
    }
}
