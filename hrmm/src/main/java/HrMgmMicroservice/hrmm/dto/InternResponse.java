package HrMgmMicroservice.hrmm.dto;

import HrMgmMicroservice.hrmm.entity.Intern;
import HrMgmMicroservice.hrmm.entity.OnBoardingStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Data
@RequiredArgsConstructor
@AllArgsConstructor

public class InternResponse {

    private Long id;
    private String name;
    private String email;
    private String department;
    private String phone;
    private LocalDateTime joiningDate;

    private OnBoardingStatus onBoardingStatus=OnBoardingStatus.REGISTERED;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


    public static InternResponse fromEntity(Intern intern){

        InternResponse response = new InternResponse();

        response.setId(intern.getId());
        response.setName(intern.getName());
        response.setEmail(intern.getEmail());
        response.setDepartment(intern.getDepartment());
        response.setPhone(intern.getPhone());
        response.setJoiningDate(intern.getJoiningDate());
      response.setOnBoardingStatus(intern.getOnBoardingStatus());
        response.setCreatedAt(intern.getCreatedAt());
        response.setUpdatedAt(intern.getUpdatedAt());
        return response;
    }


}
