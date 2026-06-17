package com.ariback.agendar_horarios.service;

import com.ariback.agendar_horarios.infratructure.entity.Agendamento;
import com.ariback.agendar_horarios.infratructure.repository.AgendamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;

    public Agendamento salvarAgendamento(Agendamento agendamento) {
        LocalDateTime horaAgendamento = agendamento.getDataHoraAgendamento();
        LocalDateTime horaFim = agendamento.getDataHoraAgendamento().plusHours(1);

        List<Agendamento> agendados = agendamentoRepository.findByServicoAndDataHoraAgendamentoBetween(
                agendamento.getServico(), horaAgendamento, horaFim
        );

        if (!agendados.isEmpty()) {
            throw new RuntimeException("Horário já está preenchido.");
        } else {
            return agendamentoRepository.save(agendamento);
        }
    }

    public void deletarAgendamento(LocalDateTime dataHoraAgendamento, String cliente) {
        Agendamento agendamento = agendamentoRepository.findByDataHoraAgendamentoAndCliente(dataHoraAgendamento, cliente);

        if (Objects.nonNull(agendamento)) {
            agendamentoRepository.delete(agendamento);
        } else {
            throw new RuntimeException("Agendamento não encontrado.");
        }
    }

    public List<Agendamento> buscarAgendamentosDias(LocalDate data, String cliente) {
        LocalDateTime primeiraHoraDia = data.atStartOfDay();
        LocalDateTime dataFinalDia = data.atTime(23, 59, 59);

        return agendamentoRepository.findByDataHoraAgendamentoBetweenAndCliente(primeiraHoraDia, dataFinalDia, cliente);
    }

    public Agendamento alterarAgendamento(Agendamento agendamento, String cliente, LocalDateTime dataHoraAgendamento) {
        Agendamento agenda = agendamentoRepository.findByDataHoraAgendamentoAndCliente(dataHoraAgendamento, cliente);

        if (Objects.isNull(agenda)) {
            throw new RuntimeException("Horário NÃO está preenchido.");
        }

        agenda.setServico(agendamento.getServico());
        return agendamentoRepository.save(agenda);
    }
}
