package com.example.leave_request.entity;

import java.util.Date;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
  
/**
 * 休暇申請とステータス
 * LeaveRequests
 */
@Entity  
@Table(name="leave_requests")
public class LeaveRequests {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private Date startDate;

    @Column(nullable = false)
    private Date endDate;

    @Column(nullable = false, length = 500)
    private String reason;

    @ManyToOne 
    @JoinColumn (name= "status_id")
    private LeaveStatuses leaveStatuses;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LeaveStatuses getLeaveStatuses() {
        return leaveStatuses;
    }

    public void setLeaveStatuses(LeaveStatuses leaveStatuses) {
        this.leaveStatuses = leaveStatuses;
    }
}
