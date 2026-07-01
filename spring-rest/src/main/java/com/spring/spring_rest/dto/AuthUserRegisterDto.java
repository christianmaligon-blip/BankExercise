package com.spring.spring_rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class AuthUserRegisterDto {
 
  @NotBlank
  @NotNull
  @Size(min=2, max=50, message="Must be 2 to 50 characters")
  private String username;
  
  @NotBlank
  @NotNull
  @Pattern(
      regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",
      message = "Password must be at least 8 characters long, "
          + "contain at least one uppercase letter, one lowercase letter, "
          + "one number, and one special character (@$!%*?&)"
  )
  private String password;
  
  public AuthUserRegisterDto(String username, String password) {
    this.username = username;
    this.password = password;
  }

  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }
}
