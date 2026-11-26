package HrMgmMicroservice.hrmm.dto;

import HrMgmMicroservice.hrmm.entity.OnBoardingStatus;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public class InternRequest {

    @NotBlank(message = "id is required")
    private Long id;

    @NotBlank(message = "name is required")
    private String name;

    @NotBlank(message = "email is required")
    @Email(message = "email is required")
    private String email;

    @NotBlank(message = "Department is required")
    private String department;

    private String phone;

    @NotBlank(message = "joining is required ")
    private LocalDateTime joiningDate;

    @Enumerated(EnumType.STRING)
   private OnBoardingStatus onBoardingStatus=OnBoardingStatus.REGISTERED;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public LocalDateTime getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(LocalDateTime joiningDate) {
        this.joiningDate = joiningDate;
    }


    public OnBoardingStatus getOnBoardingStatus() {
        return onBoardingStatus;
    }

    public void setOnBoardingStatus(OnBoardingStatus onBoardingStatus) {
        this.onBoardingStatus = onBoardingStatus;
    }

    public InternRequest(Long id, String name, String email, String department, String phone, LocalDateTime joiningDate) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.phone = phone;
        this.joiningDate = joiningDate;
    }

    public InternRequest() {
    }

}