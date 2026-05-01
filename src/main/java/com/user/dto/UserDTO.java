package com.user.dto;


import jakarta.validation.constraints.*;
import lombok.Data;


@Data
public class UserDTO {

    // create filed

    @NotBlank(
        groups = ValidationGroups.Create.class,
        message = "Name cannot be blank"
    )
    @Size(
        max = 128,
        groups = ValidationGroups.Create.class,
        message = "Name max 128 characters"
    )
    private String name;

    @NotBlank(
        groups = ValidationGroups.Create.class,
        message = "Email cannot be blank"
    )
    @Email(
        groups = ValidationGroups.Create.class,
        message = "Invalid email"
    )
    private String email;

    @NotBlank(
        groups = ValidationGroups.Create.class,
        message = "Mobile cannot be blank"
    )
    @Pattern(
        regexp = "^[6789]\\d{9}$",
        groups = ValidationGroups.Create.class,
        message = "Invalid mobile number"
    )
    private String mobile;

    @NotNull(
        groups = ValidationGroups.Create.class,
        message = "Gender required"
    )
    private Integer gender;

    // update filed
    

    @NotBlank(
        groups = ValidationGroups.Update.class,
        message = "Email cannot be blank"
    )
    @Email(
        groups = ValidationGroups.Update.class,
        message = "Invalid email"
    )
    private String updateEmail;

    @NotBlank(
        groups = ValidationGroups.Update.class,
        message = "Mobile cannot be blank"
    )
    @Pattern(
        regexp = "^[6789]\\d{9}$",
        groups = ValidationGroups.Update.class,
        message = "Invalid mobile number"
    )
    private String updateMobile;

    // FORGOT PASSWORD FIELDS

    @NotBlank(
        groups = ValidationGroups.ForgotPassword.class,
        message = "Password cannot be blank"
    )
    @Size(
        min = 8,
        max = 50,
        groups = ValidationGroups.ForgotPassword.class,
        message = "Password min 8 characters"
    )
    private String password;
    
   // GETTERS
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getMobile() { return mobile; }
    public Integer getGender() { return gender; }
    public String getUpdateEmail() { return updateEmail; }
    public String getUpdateMobile() { return updateMobile; }
    public String getPassword() { return password; }
    
    // SETTERS
    
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setMobile(String mobile) { this.mobile = mobile; }
    public void setGender(Integer gender) { this.gender = gender; }
    public void setUpdateEmail(String updateEmail) { this.updateEmail = updateEmail; }
    public void setUpdateMobile(String updateMobile) { this.updateMobile = updateMobile; }
    public void setPassword(String password) { this.password = password; }
}


 