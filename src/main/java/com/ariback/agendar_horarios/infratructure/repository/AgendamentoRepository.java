package com.ariback.agendar_horarios.infratructure.repository;

import com.ariback.agendar_horarios.infratructure.entity.Agendamento;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {

    // Buscar agendamentos por serviço dentro de um intervalo de datas
    List<Agendamento> findByServicoAndDataHoraAgendamentoBetween(String servico, LocalDateTime dataInicio, LocalDateTime dataFim);

    // Buscar agendamentos por serviço
    List<Agendamento> findByServico(String servico);

    // Deletar agendamentos por data e cliente
    @Transactional
    void deleteByDataHoraAgendamentoAndCliente(LocalDateTime dataHoraAgendamento, String cliente);

    // Buscar agendamentos entre datas para um cliente específico
    List<Agendamento> findByDataHoraAgendamentoBetweenAndCliente(LocalDateTime dataHoraInicial, LocalDateTime dataHoraFinal, String cliente);

    // Buscar agendamento por data/hora e cliente
    Agendamento findByDataHoraAgendamentoAndCliente(LocalDateTime dataHoraAgendamento, String cliente);
}
