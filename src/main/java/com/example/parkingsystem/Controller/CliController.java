package com.example.parkingsystem.Controller;

import com.example.parkingsystem.Entity.*;
import com.example.parkingsystem.Services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Scanner;

@Component
public class CliController implements CommandLineRunner {

    @Autowired
    private UserService userService;

    @Autowired
    private VechicleService vechicleService;

    @Autowired
    private ParkingSlotService parkingSlotService;

    @Autowired
    private FeeService feeService;

    @Autowired
    private ReportService reportService;

    @Override
    public void run(String... args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== MULTI-LEVEL PARKING SYSTEM =====");
            System.out.println("1. User Management (Add, View, Update, Delete Data)");
            System.out.println("2. Vehicle Management (Add, View, Update, Delete Data)");
            System.out.println("3. Parking Slot Management (Add, View, Update, Delete Data)");
            System.out.println("4. Parking Operations (Allocate, Release, View Occupancy)");
            System.out.println("5. Exit");
            System.out.print("Select an option: ");
            
            int choice = getInt(sc);

            try {
                switch (choice) {
                    case 1: userMenu(sc); break;
                    case 2: vehicleMenu(sc); break;
                    case 3: slotMenu(sc); break;
                    case 4: operationsMenu(sc); break;
                    case 5:
                        System.out.println("Exiting System. Goodbye!");
                        sc.close();
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void userMenu(Scanner sc) {
        System.out.println("\n--- USER MANAGEMENT ---");
        System.out.println("1. Add Data (User)");
        System.out.println("2. View Data (All Users)");
        System.out.println("3. Update Data (User)");
        System.out.println("4. Delete Data (User)");
        System.out.print("Select: ");
        int choice = getInt(sc);
        
        if (choice == 1) {
            System.out.print("Enter User Name: ");
            String name = sc.nextLine();
            System.out.print("Enter User Contact Number: ");
            String number = sc.nextLine();
            System.out.print("Enter User Location: ");
            String location = sc.nextLine();
            UserEntity user = new UserEntity();
            user.setUser_name(name);
            user.setUser_number(number);
            user.setUser_location(location);
            userService.createUser(user);
            System.out.println("Data Added: User registered successfully!");
        } else if (choice == 2) {
            System.out.println("\n--- All Users ---");
            for(UserEntity u : userService.getAllUsers()) {
                System.out.println("ID: " + u.getUser_id() + " | Name: " + u.getUser_name() + " | Contact: " + u.getUser_number());
            }
            System.out.println("Data Viewed Successfully.");
        } else if (choice == 3) {
            System.out.print("Enter User ID to update: ");
            Long id = Long.parseLong(sc.nextLine());
            UserEntity user = userService.getUserById(id).orElseThrow(() -> new RuntimeException("User not found"));
            System.out.print("Enter New Name (leave blank to skip): ");
            String name = sc.nextLine();
            if(!name.isEmpty()) user.setUser_name(name);
            System.out.print("Enter New Contact Number (leave blank to skip): ");
            String num = sc.nextLine();
            if(!num.isEmpty()) user.setUser_number(num);
            userService.createUser(user);
            System.out.println("Data Updated: User details saved successfully!");
        } else if (choice == 4) {
            System.out.print("Enter User ID to delete: ");
            Long id = Long.parseLong(sc.nextLine());
            userService.deleteUser(id);
            System.out.println("Data Deleted: User removed successfully!");
        }
    }

    private void vehicleMenu(Scanner sc) {
        System.out.println("\n--- VEHICLE MANAGEMENT ---");
        System.out.println("1. Add Data (Vehicle)");
        System.out.println("2. View Data (All Vehicles)");
        System.out.println("3. Update Data (Vehicle)");
        System.out.println("4. Delete Data (Vehicle)");
        System.out.print("Select: ");
        int choice = getInt(sc);

        if (choice == 1) {
            System.out.print("Enter User ID to link vehicle: ");
            Long userId = Long.parseLong(sc.nextLine());
            UserEntity user = userService.getUserById(userId).orElseThrow(() -> new RuntimeException("User not found"));
            System.out.print("Enter Vehicle Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Vehicle Type (Bike/Car/Truck): ");
            String type = sc.nextLine();
            System.out.print("Enter License Plate / Number: ");
            String number = sc.nextLine();
            VechicleEntity vehicle = new VechicleEntity();
            vehicle.setVechicle_name(name);
            vehicle.setVehicle_type(type);
            vehicle.setVehicle_number(number);
            vehicle.setUser(user);
            vechicleService.registerVehicle(vehicle);
            System.out.println("Data Added: Vehicle registered successfully!");
        } else if (choice == 2) {
            System.out.println("\n--- All Vehicles ---");
            for(VechicleEntity v : vechicleService.getAllVehicles()) {
                System.out.println("ID: " + v.getVehicle_id() + " | Number: " + v.getVehicle_number() + " | Type: " + v.getVehicle_type() + " | Linked User ID: " + (v.getUser() != null ? v.getUser().getUser_id() : "None"));
            }
            System.out.println("Data Viewed Successfully.");
        } else if (choice == 3) {
            System.out.print("Enter Vehicle ID to update: ");
            Long id = Long.parseLong(sc.nextLine());
            VechicleEntity vehicle = vechicleService.getVehicleById(id).orElseThrow(() -> new RuntimeException("Vehicle not found"));
            System.out.print("Enter New Type (Bike/Car/Truck, leave blank to skip): ");
            String type = sc.nextLine();
            if(!type.isEmpty()) vehicle.setVehicle_type(type);
            vechicleService.registerVehicle(vehicle); // acts as save/update
            System.out.println("Data Updated: Vehicle details saved successfully!");
        } else if (choice == 4) {
            System.out.print("Enter Vehicle ID to delete: ");
            Long id = Long.parseLong(sc.nextLine());
            vechicleService.deleteVehicle(id);
            System.out.println("Data Deleted: Vehicle removed successfully!");
        }
    }

    private void slotMenu(Scanner sc) {
        System.out.println("\n--- PARKING SLOT MANAGEMENT ---");
        System.out.println("1. Add Data (Parking Slot)");
        System.out.println("2. View Data (All Slots)");
        System.out.println("3. Update Data (Parking Slot)");
        System.out.println("4. Delete Data (Parking Slot)");
        System.out.print("Select: ");
        int choice = getInt(sc);

        if (choice == 1) {
            System.out.print("Enter Floor Number (e.g. 1, 2): ");
            Integer floorNum = Integer.parseInt(sc.nextLine());
            System.out.print("Enter Slot Number (e.g. A1, B2): ");
            String slotNum = sc.nextLine();
            System.out.print("Enter Slot Type (Bike/Car/Truck): ");
            String type = sc.nextLine();
            ParkingSlotEntity slot = new ParkingSlotEntity();
            slot.setFloor_number(floorNum);
            slot.setSlot_number(slotNum);
            slot.setSlot_type(type);
            slot.setSlot_status("AVAILABLE");
            parkingSlotService.createParkingSlot(slot);
            System.out.println("Data Added: Parking slot added successfully!");
        } else if (choice == 2) {
            System.out.println("\n--- All Parking Slots ---");
            for(ParkingSlotEntity s : parkingSlotService.getAllParkingSlots()) {
                System.out.println("ID: " + s.getSlot_id() + " | Num: " + s.getSlot_number() + " | Type: " + s.getSlot_type() + " | Status: " + s.getSlot_status());
            }
            System.out.println("Data Viewed Successfully.");
        } else if (choice == 3) {
            System.out.print("Enter Slot ID to update: ");
            Long id = Long.parseLong(sc.nextLine());
            ParkingSlotEntity slot = parkingSlotService.getParkingSlotById(id).orElseThrow(() -> new RuntimeException("Slot not found"));
            System.out.print("Enter New Slot Type (Bike/Car/Truck, leave blank to skip): ");
            String type = sc.nextLine();
            if(!type.isEmpty()) slot.setSlot_type(type);
            parkingSlotService.createParkingSlot(slot);
            System.out.println("Data Updated: Slot details saved successfully!");
        } else if (choice == 4) {
            System.out.print("Enter Slot ID to delete: ");
            Long id = Long.parseLong(sc.nextLine());
            parkingSlotService.deleteParkingSlot(id);
            System.out.println("Data Deleted: Slot removed successfully!");
        }
    }

    private void operationsMenu(Scanner sc) {
        System.out.println("\n--- PARKING OPERATIONS ---");
        System.out.println("1. Allocate Slot (Vehicle Entry)");
        System.out.println("2. Release Slot (Vehicle Exit & Billing)");
        System.out.println("3. View Available Slots");
        System.out.println("4. View Occupied Slots");
        System.out.print("Select: ");
        int choice = getInt(sc);

        if (choice == 1) {
            System.out.print("Enter Vehicle ID to allocate slot: ");
            Long vehicleId = Long.parseLong(sc.nextLine());
            VechicleEntity vehicle = vechicleService.getVehicleById(vehicleId).orElseThrow(() -> new RuntimeException("Vehicle not found"));
            ParkingSlotEntity slot = parkingSlotService.allocateSlot(vehicle);
            System.out.println("Operation Success: Slot " + slot.getSlot_number() + " allocated successfully for " + vehicle.getVehicle_number());
        } else if (choice == 2) {
            System.out.print("Enter Slot ID to release: ");
            Long slotId = Long.parseLong(sc.nextLine());
            ParkingSlotEntity slot = parkingSlotService.getParkingSlotById(slotId).orElseThrow(() -> new RuntimeException("Slot not found"));
            
            if ("AVAILABLE".equals(slot.getSlot_status())) {
                System.out.println("Slot is already available!");
                return;
            }

            VechicleEntity vehicle = slot.getCurrentVehicle();
            if (vehicle == null) {
                System.out.println("Error: No vehicle found currently occupying this slot!");
                return;
            }

            UserEntity user = vehicle.getUser();

            LocalDateTime entryTime = slot.getEntry_time();
            LocalDateTime exitTime = LocalDateTime.now();
            Duration duration = Duration.between(entryTime, exitTime);
            if (duration.toHours() == 0) duration = Duration.ofHours(1); // min 1 hour

            FeeEntity fee = new FeeEntity();
            fee.setVehicle_type(slot.getSlot_type());
            fee = feeService.calculateAndCreateFee(fee, duration);

            ReportEntity report = new ReportEntity();
            report.setSlot_number(slot.getSlot_number());
            report.setEntry_time(entryTime);
            report.setExit_time(exitTime);
            report.setSlot_status("COMPLETED");
            report.setParkingSlot(slot);
            report.setVehicle(vehicle);
            report.setFee(fee);
            reportService.createReport(report);

            parkingSlotService.releaseSlot(slotId);

            String receipt = String.format(
                "\n================ PARKING RECEIPT ================\n" +
                "User Name      : %s\n" +
                "Phone No       : %s\n" +
                "Vehicle Name   : %s\n" +
                "Vehicle Type   : %s\n" +
                "License Plate  : %s\n" +
                "Entry Time     : %s\n" +
                "Exit Time      : %s\n" +
                "Duration (hrs) : %d\n" +
                "Fare Amount    : Rs. %.2f\n" +
                "=================================================",
                user != null ? user.getUser_name() : "N/A", 
                user != null ? user.getUser_number() : "N/A",
                vehicle.getVechicle_name(), vehicle.getVehicle_type(), vehicle.getVehicle_number(),
                entryTime, exitTime, duration.toHours(), fee.getFee_amount()
            );

            System.out.println(receipt);

            try {
                java.nio.file.Files.writeString(
                    java.nio.file.Paths.get("Receipt_" + vehicle.getVehicle_number() + ".txt"), 
                    receipt
                );
                System.out.println("Receipt successfully saved as: Receipt_" + vehicle.getVehicle_number() + ".txt");
            } catch (Exception e) {
                System.out.println("Could not save receipt file: " + e.getMessage());
            }

        } else if (choice == 3) {
            System.out.println("--- Available Slots ---");
            for (ParkingSlotEntity s : parkingSlotService.getAllParkingSlots()) {
                if ("AVAILABLE".equals(s.getSlot_status())) {
                    System.out.println("ID: " + s.getSlot_id() + " | Num: " + s.getSlot_number() + " | Type: " + s.getSlot_type());
                }
            }
        } else if (choice == 4) {
            System.out.println("--- Occupied Slots ---");
            for (ParkingSlotEntity s : parkingSlotService.getAllParkingSlots()) {
                if ("OCCUPIED".equals(s.getSlot_status())) {
                    System.out.println("ID: " + s.getSlot_id() + " | Num: " + s.getSlot_number() + " | Type: " + s.getSlot_type() + " | Entry Time: " + s.getEntry_time());
                }
            }
        }
    }

    private int getInt(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            return -1;
        }
    }
}