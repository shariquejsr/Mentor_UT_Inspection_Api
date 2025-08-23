package com.company.UtInspection.entitys;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "inspectionrecord")
public class InspectionRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  long id;

    @Column(name = "pipe_id")
    private long pipeId;
    @CreationTimestamp
    @Column(name="inspection_date", updatable=false)
    private LocalDateTime inspectionDate;
    private  String weld_condition;
    @Column(name = "corrision_status")
    private String corrisionStatus;
    @Column(name = "defects_type")
    private String  defectType;
    private  String comments;
    private  String  status;

    @ManyToOne
    @JoinColumn(name = "engineer_id", referencedColumnName = "id")
    public Engineer engineer;

    public Engineer getEngineer(){
        return this.engineer;
    }
}
