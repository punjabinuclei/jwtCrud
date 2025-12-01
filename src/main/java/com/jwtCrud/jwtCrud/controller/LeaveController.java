package com.jwtCrud.jwtCrud.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jwtCrud.jwtCrud.model.LeaveRequest;
import com.jwtCrud.jwtCrud.service.LeaveService;
import com.jwtCrud.jwtCrud.util.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/leave")
public class LeaveController {

    @Autowired
    JwtUtil jwtUtil;

    @Autowired
    LeaveService leaveService;

    @PostMapping("/user")
    public ResponseEntity<Object> addLeaveRequest(
            @RequestHeader("Authorization") String authHeader,
            @RequestBody LeaveRequest leaveRequest) {

        String jwt = authHeader.substring(7);
        String userName = jwtUtil.extractUsername(jwt);

        return leaveService.addLeaveRequest(userName, leaveRequest);
    }

    @PutMapping("/comment")
    public ResponseEntity<Object> updateUserComment(
            @RequestHeader("Authorization") String authHeader,
            @RequestParam int leaveId, @RequestParam String comment) {
        String jwt = authHeader.substring(7);
        String userName = jwtUtil.extractUsername(jwt);

        return leaveService.updateUserComment(userName, leaveId, comment);
    }

    @GetMapping("/user")
    public ResponseEntity<Object> getLeaves(@RequestHeader("Authorization") String authHeader) {
        String jwt = authHeader.substring(7);
        String userName = jwtUtil.extractUsername(jwt);

        return leaveService.getLeaves(userName);
    }

    @PutMapping("/status")
    public ResponseEntity<Object> updateLeaveStatus(
            @RequestHeader("Authorization") String authHeader,
            @RequestParam int leaveId, @RequestParam String status) {
        String jwt = authHeader.substring(7);
        String userName = jwtUtil.extractUsername(jwt);

        return leaveService.updateLeaveStatus(userName, leaveId, status);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteLeave(@RequestHeader("Authorization") String authHeader,
            @PathVariable int id) {
        String jwt = authHeader.substring(7);
        String userName = jwtUtil.extractUsername(jwt);

        return leaveService.deleteLeave(userName, id);
    }

    @GetMapping("/days")
    public ResponseEntity<Object> getLeaveByNoOfDays(
            @RequestHeader("Authorization") String authHeader,
            @RequestParam int noOfDays) {
        String jwt = authHeader.substring(7);
        String userName = jwtUtil.extractUsername(jwt);

        return leaveService.getLeaveByNoOfDays(userName, noOfDays);
    }

}
