package com.api.logs.controller;

import com.api.logs.dto.ApiResponse;
import com.api.logs.dto.LogRequest;
import com.api.logs.model.Log;
import com.api.logs.service.LogService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/logs")
public class LogController {

    private final LogService logService;

    public LogController(LogService logService) {
        this.logService = logService;
    }

    @GetMapping("/{orderID}")
    public ResponseEntity<ApiResponse<List<Log>>> getLogsByID(@PathVariable Long orderID){
        List<Log> logs = this.logService.getLogsByOrderID(orderID);
        return ResponseEntity.ok(ApiResponse.success("Logs retrieved successfully!", logs));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Log>> saveLog(@RequestBody LogRequest request){
        Log logSaved = this.logService.saveLog(request.getEvent(), request.getMessage(), request.getOrderID());
        return ResponseEntity.ok(ApiResponse.success("Log "+logSaved.getEvent()+" saved with success!", logSaved));
    }
}
