package com.ra.repository;

import com.ra.model.dto.response.ResponseDto;
import com.ra.model.entity.BuildingDB;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface BuildingDBRepository extends JpaRepository<BuildingDB, Integer> {
    boolean existsByBuildingName(String buildingName);
    @Query("select b from BuildingDB b where b.buildingName like concat('%',:searchName,'%') ")
    Page<ResponseDto> searchBuildingByBuildingName(@Param("searchName") String name, Pageable pageable);
    @Query("select b from BuildingDB b where b.status = :search")
    Page<ResponseDto> searchBuildingByStatus(@Param("search") int status, Pageable pageable);
}
