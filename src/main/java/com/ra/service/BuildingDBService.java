package com.ra.service;

import com.ra.exception.HttpConflict;
import com.ra.exception.HttpNotFound;
import com.ra.model.dto.request.RequestDto;
import com.ra.model.dto.response.ResponseDto;
import com.ra.model.dto.response.ResponseWrapper;
import com.ra.model.entity.BuildingDB;
import com.ra.repository.BuildingDBRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class BuildingDBService {
    @Autowired
    private BuildingDBRepository buildingDBRepository;

    @Autowired
    private UploadFile uploadFile;

    public ResponseEntity<?> getAllBuildings() {
        Pageable pageable = PageRequest.of(0, 5);
        Page<BuildingDB> buildings = buildingDBRepository.findAll(pageable);

        ResponseWrapper<Page<BuildingDB>> responseWrapper = ResponseWrapper.<Page<BuildingDB>>builder()
                .success(true)
                .message("Get all buildings are Successfully")
                .data(buildings)
                .httpStatus(HttpStatus.OK.value())
                .build();
        return new ResponseEntity<>(responseWrapper, HttpStatus.OK);
    }

    public ResponseEntity<?> addBuilding(RequestDto requestDto) {
        String url = uploadFile.uploadFile(requestDto.getDesign());

        if(buildingDBRepository.existsByBuildingName(requestDto.getBuildingName())){
            throw new HttpConflict("Building Name is already Exist");
        }

        BuildingDB buildingDB = BuildingDB.builder()
                .buildingName(requestDto.getBuildingName())
                .buildingArea(requestDto.getBuildingArea())
                .areaUnit(requestDto.getAreaUnit())
                .startDate(requestDto.getStartDate())
                .time(requestDto.getTime())
                .timeUnit(requestDto.getTimeUnit())
                .design(url)
                .content(requestDto.getContent())
                .build();

        BuildingDB savedBuildingDB = buildingDBRepository.save(buildingDB);

        ResponseWrapper<?> responseWrapper = ResponseWrapper.builder()
                .success(true)
                .message("Add building successfully")
                .data(savedBuildingDB)
                .httpStatus(HttpStatus.OK.value())
                .build();

        return new ResponseEntity<>(responseWrapper, HttpStatus.OK);
    }

    public ResponseEntity<?> update(int id, RequestDto requestUpdateDto){
        BuildingDB oldBuilding = findById(id);

        if(buildingDBRepository.existsByBuildingName(requestUpdateDto.getBuildingName())
        && !requestUpdateDto.getBuildingName().equals(oldBuilding.getBuildingName())){
            throw new HttpConflict("Building Name is already Exist");
        }

        String url;
        if(requestUpdateDto.getDesign() != null && !requestUpdateDto.getDesign().isEmpty()){
            url = uploadFile.uploadFile(requestUpdateDto.getDesign());
        } else {
            url = oldBuilding.getDesign();
        }

        BuildingDB newBuilding = BuildingDB.builder()
                .id(id)
                .buildingName(requestUpdateDto.getBuildingName())
                .buildingArea(requestUpdateDto.getBuildingArea())
                .areaUnit(requestUpdateDto.getAreaUnit())
                .startDate(requestUpdateDto.getStartDate())
                .time(requestUpdateDto.getTime())
                .timeUnit(requestUpdateDto.getTimeUnit())
                .design(url)
                .content(requestUpdateDto.getContent())
                .build();

        BuildingDB updatedBuilding = buildingDBRepository.save(newBuilding);
        ResponseWrapper<?> responseWrapper = ResponseWrapper.builder()
                .success(true)
                .message("Update is successfully")
                .data(updatedBuilding)
                .httpStatus(HttpStatus.OK.value())
                .build();

        return new ResponseEntity<>(responseWrapper, HttpStatus.OK);
    }

    public ResponseEntity<?> changeStatus(int id){
        BuildingDB buildingDB = findById(id);

        ResponseWrapper<?> responseWrapper;
        if(buildingDB.getStatus() == 1){
            buildingDB.setStatus(2);
            responseWrapper = ResponseWrapper.builder()
                    .success(true)
                    .message("Change status successfully")
                    .data(buildingDB)
                    .httpStatus(HttpStatus.OK.value())
                    .build();
        } else if(buildingDB.getStatus() == 0){
            responseWrapper = ResponseWrapper.builder()
                    .success(false)
                    .message("Change status failed")
                    .data("Building have already canceled")
                    .httpStatus(HttpStatus.OK.value())
                    .build();
        } else if(buildingDB.getStatus() == 2){
            responseWrapper = ResponseWrapper.builder()
                    .success(false)
                    .message("Change status failed")
                    .data("Building is done")
                    .httpStatus(HttpStatus.OK.value())
                    .build();
        } else {
            responseWrapper = ResponseWrapper.builder()
                    .success(false)
                    .message("Change status failed")
                    .data("errors")
                    .httpStatus(HttpStatus.BAD_REQUEST.value())
                    .build();
        }

        return new ResponseEntity<>(responseWrapper,HttpStatus.OK);
    }

    public ResponseEntity<?> searchBuildingByName(String name){
        Pageable pageable = PageRequest.of(0, 5);
        Page<ResponseDto> buildings = buildingDBRepository.searchBuildingByBuildingName(name,pageable);

        ResponseWrapper<?> responseWrapper;
        if(buildings.isEmpty()){
            responseWrapper = ResponseWrapper.builder()
                    .success(false)
                    .message("Can not search any building by " + name)
                    .data(null)
                    .httpStatus(HttpStatus.NOT_FOUND.value())
                    .build();
        } else {
            responseWrapper = ResponseWrapper.builder()
                    .success(true)
                    .message("Building search successfully by " + name)
                    .data(buildings)
                    .httpStatus(HttpStatus.OK.value())
                    .build();
        }
        return new ResponseEntity<>(responseWrapper,HttpStatus.OK);
    }

    public ResponseEntity<?> searchBuildingsByStatus(String status){
        Pageable pageable = PageRequest.of(0, 5);
        Page<ResponseDto> buildingSearchByStatus;
        ResponseWrapper<?> responseWrapper;


        if(status.equals("canceled") || status.equals("Canceled")){
            buildingSearchByStatus = buildingDBRepository.searchBuildingByStatus(0,pageable);
            responseWrapper = ResponseWrapper.builder()
                    .success(true)
                    .message("Search status successfully by " + status)
                    .data(buildingSearchByStatus)
                    .httpStatus(HttpStatus.OK.value())
                    .build();
        } else if(status.equals("progressing") || status.equals("Progressing")){
            buildingSearchByStatus = buildingDBRepository.searchBuildingByStatus(1,pageable);
            responseWrapper = ResponseWrapper.builder()
                    .success(true)
                    .message("Search status successfully by " + status)
                    .data(buildingSearchByStatus)
                    .httpStatus(HttpStatus.OK.value())
                    .build();
        } else if(status.equals("done") || status.equals("Done")){
            buildingSearchByStatus = buildingDBRepository.searchBuildingByStatus(2,pageable);
            responseWrapper = ResponseWrapper.builder()
                    .success(true)
                    .message("Search status successfully by " + status)
                    .data(buildingSearchByStatus)
                    .httpStatus(HttpStatus.OK.value())
                    .build();
        } else {
            responseWrapper = ResponseWrapper.builder()
                    .success(false)
                    .message("Search status failed by " + status)
                    .data(null)
                    .httpStatus(HttpStatus.OK.value())
                    .build();
        }

        return new ResponseEntity<>(responseWrapper,HttpStatus.OK);
    }

    public BuildingDB findById(int id){
        return buildingDBRepository.findById(id).orElseThrow(() ->
                new HttpNotFound("Not found Building by id " + id));
    }
}
