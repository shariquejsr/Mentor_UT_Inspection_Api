package com.company.UtInspection.service;

import com.company.UtInspection.entitys.Engineer;

import java.util.List;

public interface Engineerservice {

    public Engineer savedEnginner(Engineer eng);
    public Engineer getEngineerById(Integer id);
    public List<Engineer> getAllEngineers();
}
