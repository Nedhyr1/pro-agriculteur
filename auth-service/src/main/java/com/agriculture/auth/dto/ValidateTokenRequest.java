package com.agriculture.auth.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//===== ValidateTokenRequest =====
@Data
@NoArgsConstructor
@AllArgsConstructor
public
class ValidateTokenRequest {
 
 @NotBlank(message = "Le token est requis")
 private String token;
}