package com.company.UtInspection.controller;

import com.company.UtInspection.entitys.InspectionRecord;
import com.company.UtInspection.repositorys.EngineerRepository;
import com.company.UtInspection.repositorys.InspectionRecordRepository;
import com.company.UtInspection.service.InspectionRecordService_impl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class InspectionRecordController {

    @Autowired
    private InspectionRecordService_impl serv;

    @PostMapping("/create")
    public String createRecord(@RequestBody InspectionRecord record){
       String res= serv.createInspectionRecord(record);
       return res;

    }

    @GetMapping("/get/corrision")
    public List<InspectionRecord> getCorrodedPipe(){
        List<InspectionRecord> records=serv.getCorrodedPipe();
        return records;
    }

    @GetMapping("/getAll")
    public List<InspectionRecord> getAllRecords(){
        List<InspectionRecord> records = serv.getAllRecords();
        return  records;
    }
}
