package org.example.DAO.Interface;

import org.example.Model.PC;
import org.example.Model.Zone;

import java.time.LocalDateTime;
import java.util.List;

public interface IPC {
    void addComputer(PC pc);
    void updateComputer(PC pc);
    boolean deleteComputer(int id);
    PC findById(int id);
    List<PC> findAll();
    List<PC> findByZone(int zoneId);
    List<PC> findAvailableByZone(int zoneId, LocalDateTime start, LocalDateTime end);
}
