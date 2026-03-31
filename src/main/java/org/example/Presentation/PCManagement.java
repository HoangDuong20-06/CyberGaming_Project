package org.example.Presentation;

import org.example.Service.PCService;
import org.example.util.InputUtil;

public class PCManagement {
    private PCService pcService = new PCService();
    public void start() {

        while (true) {

            System.out.println("""
                    --- COMPUTER MANAGEMENT ---
                    1. Add Computer
                    2. Update Computer
                    3. Delete Computer
                    4. View Computers
                    5. Back
                    """);
            int c = InputUtil.getInt("Choose:");
            switch (c) {

                case 1:
                    pcService.addComputer();
                    break;

                case 2:
                    pcService.updateComputer();
                    break;

                case 3:
                    pcService.deleteComputer();
                    break;

                case 4:
                    pcService.viewComputers();
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid!");
            }
        }
    }
}