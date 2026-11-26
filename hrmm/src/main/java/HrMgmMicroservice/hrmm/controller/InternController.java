package HrMgmMicroservice.hrmm.controller;

import HrMgmMicroservice.hrmm.dto.InternRequest;
import HrMgmMicroservice.hrmm.dto.InternResponse;
import HrMgmMicroservice.hrmm.entity.Intern;
import HrMgmMicroservice.hrmm.entity.OnBoardingStatus;
import HrMgmMicroservice.hrmm.repository.InternRepository;
import HrMgmMicroservice.hrmm.service.InternService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/Interns")
public class InternController {

    private InternService service;

    public InternController(InternService service) {
        this.service = service;
    }


    @PostMapping("/create")
    public  ResponseEntity<InternResponse> createIntern(@RequestBody InternRequest request){
       InternResponse  response= service.createIntern(request);

       return ResponseEntity.status( HttpStatus.CREATED)
                .body(response);

    }

    @GetMapping("/getAllInterns")
    public ResponseEntity<List<InternResponse>>getAllInterns(){
       return ResponseEntity.ok(service.getAllInterns());

    }

    @GetMapping("getIntern/{id}")
    public ResponseEntity<InternResponse> getInternById(@PathVariable Long id){
        InternResponse response=service.getInternById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("updateIntern/{id}")
    public ResponseEntity<InternResponse> updateById(@PathVariable Long id, @RequestBody InternRequest request){
        InternResponse response=service.updateIntern(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("delete/{id}")
    public String deleteById(@PathVariable Long id){
       return service.deleteIntern(id);

    }

    @PutMapping("/{id}/status")
    public ResponseEntity<InternResponse> updateOnboardingStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {

        // Safely check both lowercase and uppercase variations just in case
        String statusStr = request.get("onBoardingStatus");
        if (statusStr == null) {
            statusStr = request.get("onboardingStatus");
        }

        if (statusStr == null) {
            throw new IllegalArgumentException("Status key is missing in JSON body!");
        }

        OnBoardingStatus status = OnBoardingStatus.valueOf(statusStr.toUpperCase());
        InternResponse response = service.updateOnBoardingStatus(id, status);

        return ResponseEntity.ok(response);
    }
}
