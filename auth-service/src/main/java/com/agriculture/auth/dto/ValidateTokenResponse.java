package com.agriculture.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//===== ValidateTokenResponse =====
@Data
@NoArgsConstructor
@AllArgsConstructor
public
class ValidateTokenResponse {
 
 private Boolean valid;
 private Long userId;
 private String username;
 private String role;
 private String message;
}