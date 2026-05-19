# Smart Parking System 🚗

A simple, menu-driven Java Spring Boot application to manage a parking lot. It lets you register users, add vehicles, allocate parking slots, and automatically calculates the parking fee when a vehicle leaves.

## Features
* **User & Vehicle Management:** Register customers and their cars, bikes, or trucks.
* **Slot Allocation:** Automatically parks vehicles in the correct type of slot.
* **Billing System:** Calculates the parking fee based on how long the vehicle was parked.
* **Receipts:** Automatically saves a text file receipt when a vehicle exits.
* **MySQL Database:** All data is permanently saved in a MySQL database.

## Technologies Used
* Java 21
* Spring Boot
* Spring Data JPA (Hibernate)
* MySQL

## Setup Instructions

1. **Database Setup:** 
   Open your MySQL command line and create a database called `ParkingSystem`:
   ```sql
   CREATE DATABASE ParkingSystem;
   ```
2. **Configure Database Credentials:**
   If your MySQL username/password is not `root`/`root15`, update them in `src/main/resources/application.properties`.

3. **Run the App:**
   Start the application through your IDE or terminal. 
   Once it starts, you will see a text-based menu in your console where you can start adding data!

## How to use the CLI Menu
1. **Add Slots**: Use Option 3 to create some physical parking slots first.
2. **Add Customers**: Use Options 1 and 2 to register users and vehicles.
3. **Park & Leave**: Use Option 4 to park a vehicle and generate a billing receipt when they leave.

## Database Entities & Relationships
Here is a breakdown of the database structure:

* **UserEntity** (1 User ➡️ Many Vehicles)
  * `user_id` (Primary Key)
  * `user_name`, `user_number`, `user_location`
* **VechicleEntity** (Many Vehicles ➡️ 1 User)
  * `vehicle_id` (Primary Key)
  * `vechicle_name`, `vehicle_type`, `vehicle_number`
* **ParkingSlotEntity** (1 Slot ➡️ 1 Current Vehicle)
  * `slot_id` (Primary Key)
  * `slot_number`, `floor_number`, `slot_type`, `slot_status`, `entry_time`, `exit_time`
* **FeeEntity** 
  * `fee_id` (Primary Key)
  * `vehicle_type`, `fee_amount`
* **ReportEntity** (Ties everything together)
  * `report_id` (Primary Key)
  * *Foreign Keys*: Links to `VechicleEntity`, `ParkingSlotEntity`, and `FeeEntity` for historical receipts.
