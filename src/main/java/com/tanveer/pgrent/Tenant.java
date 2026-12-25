package com.tanveer.pgrent;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.ZoneId;

@Entity
public class Tenant {
    @Id
    @GeneratedValue
    private Long id;
    private String name, roomNumber, phone;
    private int monthlyRent;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate joiningDate;
    private int monthsPaid;
    private int extraDeposit;
    private int MAINTENANCE_AMOUNT = 1000;
    private LocalDate leavingDate;

     public LocalDate getNextDue() {
         return joiningDate.plusMonths(monthsPaid+1);
     }
    public int getRefund(){
        return Math.max(extraDeposit - MAINTENANCE_AMOUNT,0);
    }
    public boolean isRentPayable(){
        if(leavingDate!=null && !(getNextDue().isBefore(leavingDate))){
            return false;
        }
        return true;
    }

    public String getStatus() {
        LocalDate todaysDate = LocalDate.now(ZoneId.of("Asia/Kolkata"));
        if(!isRentPayable()){
            return "Covered by advance";
        } else if (getNextDue().isAfter(todaysDate)) {
            return "Upcoming";
        } else if (getNextDue().equals(todaysDate)) {
            return "Due Today";
        }
        return "Overdue";
    }


    public int getExtraDeposit() {
        return extraDeposit;
    }

    public void setExtraDeposit(int extraDeposit) {
        this.extraDeposit = extraDeposit;
    }

    public LocalDate getLeavingDate() {
        return leavingDate;
    }

    public void setLeavingDate(LocalDate leavingDate) {
        this.leavingDate = leavingDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getMonthlyRent() {
        return monthlyRent;
    }

    public void setMonthlyRent(int monthlyRent) {
        this.monthlyRent = monthlyRent;
    }

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        this.joiningDate = joiningDate;
    }

    public int getMonthsPaid() {
        return monthsPaid;
    }

    public void setMonthsPaid(int monthsPaid) {
        this.monthsPaid = monthsPaid;
    }

}
