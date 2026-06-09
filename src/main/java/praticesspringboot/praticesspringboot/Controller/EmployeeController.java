package praticesspringboot.praticesspringboot.Controller;

import org.springframework.web.bind.annotation.*;
import praticesspringboot.praticesspringboot.dto.EmployeeDto;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
//    @GetMapping(path = "/getMyScretKey")
//        public String getMyScretKey(){
//            return "My scret  key is Shreem";
//        }
    @GetMapping(path = "/{employeeId}")
    public EmployeeDto getDataById(@PathVariable Long employeeId){
       return new EmployeeDto(employeeId ,"radhika", "radhikapati@gmail.com",22, LocalDate.of(2026, 12, 4),false);
    }


    @GetMapping()
    public  String getAllEmployee(@RequestParam(required = false ) Integer age,
    @RequestParam(required =false) String sortBy){
        return "Hi age = " + age + ", sortBy = " + sortBy;
    }

  @PostMapping()
    public EmployeeDto createNewEmployee(@RequestBody EmployeeDto employeeDto){
      employeeDto.setId(89L);
      return employeeDto;
  }

  @PutMapping
    public String updateEmployee(){
        return "Upadte employee";
  }

}
