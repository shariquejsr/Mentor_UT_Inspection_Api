package com.company.UtInspection.service;

import com.company.UtInspection.entitys.Engineer;
import com.company.UtInspection.repositorys.EngineerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EngineerServiceImpl implements  Engineerservice{

    @Autowired
    private EngineerRepository engineerRepo;

    @Override
    public Engineer savedEnginner(Engineer eng) {
       engineerRepo.save(eng);
       return  eng;
    }

    @Override
    public Engineer getEngineerById(Integer id) {
        return null;
    }

    @Override
    public List<Engineer> getAllEngineers() {
        return List.of();
    }
}
