package com.example.leave_request.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.leave_request.entity.LeaveRequests;

/**
 * 休暇申請と
 * ステータス
 * リポジトリ
 * LeaveRequestsWithLeaveStatusesRepository
 */
public interface LeaveRequestsRepository extends JpaRepository<LeaveRequests, Integer> {
    
}
