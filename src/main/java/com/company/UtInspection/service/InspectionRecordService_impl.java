package com.company.UtInspection.service;

import com.company.UtInspection.entitys.Engineer;
import com.company.UtInspection.entitys.InspectionRecord;
import com.company.UtInspection.repositorys.EngineerRepository;
import com.company.UtInspection.repositorys.InspectionRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class InspectionRecordService_impl implements InspectionRecord_Service{

    @Autowired
 private InspectionRecordRepository InspectionRepo;

    @Autowired
private EngineerRepository engineerRepo;
    @Override
    public String createInspectionRecord(InspectionRecord record) {

        Engineer engineer=engineerRepo.findById(record.getEngineer().getId())
                .orElseThrow(()-> new RuntimeException("Engineer not found"));
        String name=engineer.getName();
        InspectionRepo.save(record);

        return "Record got saved by " + name;
    }

    @Override
    public List<InspectionRecord> getAllRecords() {
       List<InspectionRecord> Records =InspectionRepo.findAll();
        return Records;
    }
//
//    @Override
//    public List<InspectionRecord> getCorrodedPipe() {
//        List<InspectionRecord> records=InspectionRepo.findByCorrisionStatus("Minor");
//        return records;
//    }

    @Override
public List<InspectionRecord> getCorrodedPipe() {
    return InspectionRepo.findByCorrisionStatusIgnoreCase("minor");
}


    @Override
    public List<InspectionRecord> getWeldedPipe() {
        return List.of();
    }

    @Override
    public List<InspectionRecord> getOpenStatusPipe() {
        return List.of();
    }

    @Override
    public List<InspectionRecord> getCloseStatusPipe() {
        return List.of();
    }

    @Override
    public List<InspectionRecord> getProgressStatusPipe() {
        return List.of();
    }
}
