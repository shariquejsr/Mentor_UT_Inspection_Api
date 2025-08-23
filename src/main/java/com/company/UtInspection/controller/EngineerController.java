package com.company.UtInspection.controller;

import com.company.UtInspection.entitys.Engineer;
import com.company.UtInspection.service.EngineerServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class EngineerController {

    @Autowired
    private EngineerServiceImpl serv;

    @PostMapping("/insert")
    public Engineer createEngineer(@RequestBody Engineer eng){
        Engineer eng1 =serv.savedEnginner(eng);
        return  eng1;
    }
}
