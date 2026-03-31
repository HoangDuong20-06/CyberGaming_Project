package org.example.Service;

import org.example.ENUM.BookingStatus;
import org.example.ENUM.OrderStatus;
import org.example.ENUM.PcStatus;
import org.example.Model.Bookings;
import org.example.Model.Order;
import org.example.Model.PC;
import org.example.util.InputUtil;

import java.util.List;

public class StaffHandle {
    public class StaffHandler {
//
//        private final BookingService bookingService = new BookingService();
//        private final OrderService orderService = new OrderService();
//        private final PCService pcService = new PCService();
//        public void approveBooking() {
//            List<Bookings> list = bookingService.getByStatus(BookingStatus.PENDING);
//            list.forEach(System.out::println);
//            int id = InputUtil.getInt("Booking ID: ");
//            Bookings b = bookingService.findById(id);
//            boolean conflict = bookingService.checkConflict(
//                    b.getPcId(),
//                    b.getStartTime(),
//                    b.getEndTime()
//            );
//
//            if (conflict) {
//                System.out.println("Conflict → Reject!");
//                return;
//            }
//            b.setStatus(BookingStatus.CONFIRMED.name());
//            bookingService.update(b);
//
//            System.out.println("Approved!");
//        }
//        public void startServing() {
//            int id = InputUtil.getInt("Booking ID: ");
//            Bookings b = bookingService.findById(id);
//            b.setStatus(BookingStatus.SERVING.name());
//            bookingService.update(b);
//            PC pc = pcService.findById(b.getPcId());
//            pc.setStatus(PcStatus.USING);
//            pcService.update(pc);
//
//            System.out.println("🎮 PC is now in use!");
//        }
//        public void approveOrder() {
//            List<Order> list = orderService.getByStatus(OrderStatus.PENDING);
//            list.forEach(System.out::println);
//            int id = InputUtil.getInt("Order ID: ");
//            Order o = orderService.findById(id);
//            o.setStatus(OrderStatus.PREPARING.name());
//            orderService.update(o);
//
//            System.out.println("Preparing...");
//        }
    }
}
