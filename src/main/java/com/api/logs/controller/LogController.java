package com.api.logs.controller;

import com.api.logs.dto.ApiResponse;
import com.api.logs.dto.LogRequest;
import com.api.logs.model.Log;
import com.api.logs.service.LogService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/logs")
public class LogController {

    private final LogService logService;

    public LogController(LogService logService) {
        this.logService = logService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Log>> saveLog(@RequestBody LogRequest request){
        Log logSaved = this.logService.saveLog(request.getEvent(), request.getMessage());
        return ResponseEntity.ok(ApiResponse.success("Log "+logSaved.getEvent()+" saved with success!", logSaved));
    }
}
