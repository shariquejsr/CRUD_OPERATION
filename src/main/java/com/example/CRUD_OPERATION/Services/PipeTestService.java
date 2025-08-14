package com.example.CRUD_OPERATION.Services;

import com.example.CRUD_OPERATION.Entity.PipeTestReport;

public interface PipeTestService {

    public abstract String insertReport(PipeTestReport report);

    public abstract PipeTestReport  getReport(String location);

    public abstract String deleteReport(String name, String location);

    public abstract String updateReport(PipeTestReport report);

}