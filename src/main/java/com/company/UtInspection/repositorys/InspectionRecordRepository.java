package com.company.UtInspection.repositorys;

import com.company.UtInspection.entitys.InspectionRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InspectionRecordRepository extends JpaRepository<InspectionRecord,Long> {
  //List<InspectionRecord> findByCorrisionStatus(String corrisionStatus);
    List<InspectionRecord> findByCorrisionStatusIgnoreCase(String corrisionStatus);



}
