package com.example.CRUD_OPERATION.Services;

import com.example.CRUD_OPERATION.Entity.PipeTestReport;
import com.example.CRUD_OPERATION.Repository.PipeTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PipeTestReportImp implements  PipeTestService{

     private final PipeTest repo;

     @Autowired
     public PipeTestReportImp (PipeTest repo){
         this.repo=repo;
     }

     // inserting a report
    @Override
    public String insertReport(PipeTestReport  report) {
         if(report!=null){
             repo.save(report);
         }
        return "report got saved succesfully";
    }

    //fetching the report
    @Override
    public PipeTestReport getReport(String location) {
        Optional<PipeTestReport> report=repo.findByLocation(location);
        return report.orElse(null);
    }

    //deleting the report
    @Override
    public String deleteReport(String name, String location) {
         repo.deleteByNameAndLocation(name,location);
        return " Problem happens in this ;location is now solved " + location;
    }

    @Override
    public String updateReport(PipeTestReport  report) {
         String res="Hello";
        return res;
    }
}
