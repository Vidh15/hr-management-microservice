package HrMgmMicroservice.hrmm.service;

import HrMgmMicroservice.hrmm.dto.InternRequest;
import HrMgmMicroservice.hrmm.dto.InternResponse;
import HrMgmMicroservice.hrmm.entity.Intern;
import HrMgmMicroservice.hrmm.entity.OnBoardingStatus;
import HrMgmMicroservice.hrmm.repository.InternRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class InternService {


    private InternRepository internRepository;

    public InternService(InternRepository internRepository) {
        this.internRepository = internRepository;
    }


    @Transactional
    public InternResponse createIntern(InternRequest request){
        Intern intern= new Intern();

        intern.setId(request.getId());
        intern.setName(request.getName());
        intern.setEmail(request.getEmail());
        intern.setDepartment(request.getDepartment());
        intern.setPhone(request.getPhone());
        intern.setJoiningDate(request.getJoiningDate());
        intern.setOnBoardingStatus(request.getOnBoardingStatus());

        Intern saveIntern=internRepository.save(intern);

        InternResponse response= new InternResponse();
        response.setId(saveIntern.getId());
        response.setName(saveIntern.getName());
        response.setEmail(saveIntern.getEmail());
        response.setPhone(saveIntern.getPhone());
        response.setDepartment(saveIntern.getDepartment());
        response.setJoiningDate(saveIntern.getJoiningDate());
        response.setOnBoardingStatus(saveIntern.getOnBoardingStatus());
        response.setCreatedAt(saveIntern.getCreatedAt());
        response.setUpdatedAt(saveIntern.getUpdatedAt());

        return response;
    }
    @Transactional(readOnly = true)
    public List<InternResponse> getAllInterns(){

        //Get the data from the database
        List<Intern> interns= internRepository.findAll();

        //Empty List to store the response
        List<InternResponse> responses=new ArrayList<>();

        for(Intern intern:interns){
            InternResponse response=InternResponse.fromEntity(intern);

            responses.add(response);
        }

    return responses;

    }

@Transactional(readOnly = true)
    public InternResponse getInternById(Long id) {

        Intern interns = internRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Intern does not found with id " + id

                ));

        InternResponse response=InternResponse.fromEntity(interns);
        return response;
    }

    @Transactional
    public InternResponse updateIntern(Long id , InternRequest request){
            Intern intern = internRepository.findById(id)
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Intern not found with id " + id
                            )
                    );

            intern.setName(request.getName());
            intern.setEmail(request.getEmail());
            intern.setDepartment(request.getDepartment());
            intern.setPhone(request.getPhone());
            intern.setJoiningDate(request.getJoiningDate());
            intern.setOnBoardingStatus(request.getOnBoardingStatus());

            Intern updated = internRepository.save(intern);

            InternResponse response = InternResponse.fromEntity(updated);

            return response;
        }

        @Transactional
        public String deleteIntern(Long id){
        Intern intern=internRepository.findById(id)
                .orElseThrow(()->
                        new RuntimeException("Intern does not found id"+id));
                internRepository.delete(intern);

        return "Intern delete successfully";
        }

        @Transactional
        public InternResponse updateOnBoardingStatus(Long id, OnBoardingStatus status) {
            Intern intern= internRepository.findById(id)
                    .orElseThrow(()->
                            new RuntimeException("Intern does not found id"+id));
            intern.setOnBoardingStatus(status);

            Intern updated=internRepository.save(intern);

            InternResponse response=InternResponse.fromEntity(updated);
            return response;

        }
}
