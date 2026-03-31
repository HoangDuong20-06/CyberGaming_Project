package org.example.DAO.Interface;

import org.example.Model.Zone;

import java.util.List;

public interface IZone {
    Zone findById(int id);

    List<Zone> findAll();
}
