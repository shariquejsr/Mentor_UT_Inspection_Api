package com.company.UtInspection.repositorys;

import com.company.UtInspection.entitys.Engineer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestMapping;

@Repository
public interface EngineerRepository extends JpaRepository<Engineer,Integer> {
}
