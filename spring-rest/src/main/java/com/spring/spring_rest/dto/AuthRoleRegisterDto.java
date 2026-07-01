package com.spring.spring_rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class AuthRoleRegisterDto {
  
  @NotNull
  @NotBlank
  
  @Pattern(
      regexp = "^[A-Za-z]+$",
      message = "Role must be alphabetical characters only")
  private String name;
  
  public AuthRoleRegisterDto(String name) {
    this.name = name;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }
}
