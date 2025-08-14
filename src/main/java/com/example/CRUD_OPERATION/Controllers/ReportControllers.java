package com.example.CRUD_OPERATION.Controllers;

import com.example.CRUD_OPERATION.Entity.PipeTestReport;
import com.example.CRUD_OPERATION.Services.PipeTestReportImp;
import com.example.CRUD_OPERATION.Services.PipeTestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ReportControllers {

    @Autowired
    PipeTestReportImp service;

    @PostMapping("/insert")
public String insertReportTest(@RequestBody PipeTestReport report){
       String res = service.insertReport(report);
       return  res;

}

@GetMapping("/get")
public PipeTestReport getReport(@RequestParam String location){
        PipeTestReport report=service.getReport(location);
    return report;
}

@DeleteMapping("/delete")
public String deleteReport(@RequestParam String name, String location){
     return service.deleteReport(name,location);
}


}
