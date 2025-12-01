package com.jwtCrud.jwtCrud.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jwtCrud.jwtCrud.model.Leave;
import com.jwtCrud.jwtCrud.model.LeaveRequest;
import com.jwtCrud.jwtCrud.model.Role;
import com.jwtCrud.jwtCrud.model.User;
import com.jwtCrud.jwtCrud.repo.LeaveRepo;
import com.jwtCrud.jwtCrud.repo.UserRepo;

@Service
public class LeaveService {

    @Autowired
    LeaveRepo leaveRepo;

    @Autowired
    UserRepo userRepo;

    public ResponseEntity<Object> addLeaveRequest(String userName, LeaveRequest leaveRequest) {

        try {
            Optional<User> UserOptn = getUserFromUserName(userName);
            if (UserOptn.isEmpty()) {
                return ResponseEntity.status(404).body("User does not exist : LeaveService");
            }
            User userDb = UserOptn.get();
            Role role = userDb.getRole();

            if (!role.getRoleName().equals("USER")) {
                return ResponseEntity.status(401).body("Unauthorized : LeaveService");
            }

            Leave leave = new Leave();
            leave.setAppliedOn(leaveRequest.getAppliedOn());

        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erro in server " + e.getMessage());
        }

    }

    public ResponseEntity<Object> updateUserComment(String userName, int leaveId, String comment) {

        try {
            Optional<User> UserOptn = getUserFromUserName(userName);
            if (UserOptn.isEmpty()) {
                return ResponseEntity.status(404).body("User does not exist : LeaveService");
            }
            User userDb = UserOptn.get();
            Role role = userDb.getRole();

            if (!role.getRoleName().equals("USER")) {
                return ResponseEntity.status(401).body("Unauthorized : LeaveService");
            }

        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erro in server " + e.getMessage());
        }

    }

    public ResponseEntity<Object> getLeaves(String userName) {

        try {
            Optional<User> UserOptn = getUserFromUserName(userName);
            if (UserOptn.isEmpty()) {
                return ResponseEntity.status(404).body("User does not exist : LeaveService");
            }
            User userDb = UserOptn.get();
            Role role = userDb.getRole();

            if (!role.getRoleName().equals("USER")) {
                return ResponseEntity.status(401).body("Unauthorized : LeaveService");
            }

        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erro in server " + e.getMessage());
        }

    }

    public ResponseEntity<Object> updateLeaveStatus(String userName, int leaveId, String status) {

        try {
            Optional<User> UserOptn = getUserFromUserName(userName);
            if (UserOptn.isEmpty()) {
                return ResponseEntity.status(404).body("User does not exist : LeaveService");
            }
            User userDb = UserOptn.get();
            Role role = userDb.getRole();

            if (!role.getRoleName().equals("USER")) {
                return ResponseEntity.status(401).body("Unauthorized : LeaveService");
            }

        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erro in server " + e.getMessage());
        }

    }

    public ResponseEntity<Object> deleteLeave(String userName, int id) {
        try {
            Optional<User> UserOptn = getUserFromUserName(userName);
            if (UserOptn.isEmpty()) {
                return ResponseEntity.status(404).body("User does not exist : LeaveService");
            }
            User userDb = UserOptn.get();
            Role role = userDb.getRole();

            if (!role.getRoleName().equals("USER")) {
                return ResponseEntity.status(401).body("Unauthorized : LeaveService");
            }

        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erro in server " + e.getMessage());
        }

    }

    public ResponseEntity<Object> getLeaveByNoOfDays(String userName, int noOfDays) {
        try {
            Optional<User> UserOptn = getUserFromUserName(userName);
            if (UserOptn.isEmpty()) {
                return ResponseEntity.status(404).body("User does not exist : LeaveService");
            }
            User userDb = UserOptn.get();
            Role role = userDb.getRole();

            if (!role.getRoleName().equals("USER")) {
                return ResponseEntity.status(401).body("Unauthorized : LeaveService");
            }

        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erro in server " + e.getMessage());
        }

    }

    private Optional<User> getUserFromUserName(String emailId) {

        return userRepo.findByEmail(emailId);
    }
}
