package com.examly.springapp.model;

import lombok.Data;

@Data
public class ApiResponse {
   private String username;
   private String token;
   private String userRole;
   
}
