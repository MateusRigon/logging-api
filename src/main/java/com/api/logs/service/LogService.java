package com.api.logs.service;

import com.api.logs.model.Log;
import com.api.logs.repository.LogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogService {

    private final LogRepository logRepository;

    public LogService(LogRepository logRepository) {
        this.logRepository = logRepository;
    }

    public Log saveLog(String event, String message, Long orderID){

        Log log = new Log();

        log.setEvent(event);
        log.setMessage(message);
        log.setOrderID(orderID);

        return this.logRepository.save(log);
    }

    public List<Log> getLogsByOrderID(Long orderID){
        return this.logRepository.getLogsByOrderID(orderID);
    }
}
