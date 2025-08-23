package com.company.UtInspection.service;

import com.company.UtInspection.entitys.InspectionRecord;

import java.util.List;

public interface InspectionRecord_Service {

    public String createInspectionRecord(InspectionRecord record);
    public List<InspectionRecord>  getAllRecords();
    public List<InspectionRecord> getCorrodedPipe();
    public List<InspectionRecord> getWeldedPipe();
    public List<InspectionRecord> getOpenStatusPipe();
    public List<InspectionRecord> getCloseStatusPipe();
    public  List<InspectionRecord> getProgressStatusPipe();
}
