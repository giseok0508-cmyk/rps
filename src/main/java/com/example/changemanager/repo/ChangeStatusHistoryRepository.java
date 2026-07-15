package com.example.changemanager.repo;import com.example.changemanager.domain.*;import org.springframework.data.jpa.repository.JpaRepository;import java.util.*;
public interface ChangeStatusHistoryRepository extends JpaRepository<ChangeStatusHistory,Long>{List<ChangeStatusHistory> findByChangeRequestIdOrderByChangedAtDesc(Long id);}
