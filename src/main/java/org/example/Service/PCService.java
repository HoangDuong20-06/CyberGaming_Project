package org.example.Service;

import org.example.DAO.Interface.IPC;
import org.example.DAO.iplm.PCDAO;
import org.example.DAO.iplm.ZoneDAO;
import org.example.ENUM.PcStatus;
import org.example.Model.PC;
import org.example.Model.Zone;
import org.example.util.InputUtil;

import java.time.LocalDateTime;
import java.util.List;

public class PCService {
    private IPC pcDAO = new PCDAO();
    private ZoneDAO zoneDAO = new ZoneDAO();
    public void addComputer() {
        while (true){
            String pcNumber = InputUtil.getString("PC Number: ");
            int zoneId = InputUtil.getInt("Zone ID: ");
            String config = InputUtil.getString("Config: ");
            double price = InputUtil.getDouble("Price per hour: ");

            Zone zone = new Zone();
            zone.setId(zoneId);
            PC pc = new PC();
            pc.setPcNumber(pcNumber);
            pc.setZone(zone);
            pc.setConfig(config);
            pc.setPricePerHour(price);
            pc.setStatus(PcStatus.valueOf("AVAILABLE"));
            pcDAO.addComputer(pc);
            System.out.println("Computer added!");
            while (true) {
                String input = InputUtil.getString("Add more? (y/n): ");
                if (input.equalsIgnoreCase("y")) {
                    break;
                }
                else if (input.equalsIgnoreCase("n")) {
                    return;
                }
                else {
                    System.out.println("Please enter y or n!");
                }
            }
        }
    }
    public void updateComputer() {

        int id = InputUtil.getInt("PC ID: ");

        PC pc = pcDAO.findById(id);

        if (pc == null) {
            System.out.println("PC not found!");
            return;
        }

        String pcNumber = InputUtil.getString("New PC Number: ");
        int zoneId = InputUtil.getInt("New Zone ID: ");
        String config = InputUtil.getString("New Config: ");
        double price = InputUtil.getDouble("New Price: ");
        Zone zone = zoneDAO.findById(zoneId);
        if (zone == null) {
            System.out.println("Zone does not exist!");
            return;
        }
        pc.setPcNumber(pcNumber);
        pc.setZone(zone);
        pc.setConfig(config);
        pc.setPricePerHour(price);
        pcDAO.updateComputer(pc);
        System.out.println("Updated!");
    }
    public void deleteComputer() {
        int id = InputUtil.getInt("PC ID to delete: ");
        System.out.print("Do you want to delete? (Y/N): ");
        String confirm = InputUtil.getString("").trim().toLowerCase();
        if (confirm.equals("y")) {
            boolean deleted = pcDAO.deleteComputer(id);
            if (deleted) {
                System.out.println("Deleted!");
            } else {
                System.out.println("Not found PC with ID: " + id);
            }
        } else {
            System.out.println("Cancel delete");
        }
    }
    public void viewComputers() {
        List<PC> list = pcDAO.findAll();

        if (list.isEmpty()) {
            System.out.println("No computers!");
            return;
        }

        System.out.println("===== COMPUTER LIST =====");

        for (PC pc : list) {
            System.out.printf(
                    "ID:%d | PC:%s | Zone:%s | Price:%.0f | Status:%s\n",
                    pc.getId(),
                    pc.getPcNumber(),
                    pc.getZone().getZoneName(),
                    pc.getPricePerHour(),
                    pc.getStatus()
            );
        }
    }
    public List<PC> getAvailableByZone(int zoneId, LocalDateTime start, LocalDateTime end) {
        List<PC> list = pcDAO.findAvailableByZone(zoneId,start,end);

        if (list.isEmpty()) {
            System.out.println("No PC available in this zone!");
            return list;
        }
        System.out.println("===== AVAILABLE PC =====");
        for (PC pc : list) {
            System.out.printf(
                    "ID:%d | PC:%s | Zone:%s | Price:%.0f | Status:%s\n",
                    pc.getId(),
                    pc.getPcNumber(),
                    pc.getZone().getZoneName(),
                    pc.getPricePerHour(),
                    pc.getStatus()
            );
        }
        return list;
    }

}
