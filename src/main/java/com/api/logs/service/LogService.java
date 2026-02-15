package com.api.logs.service;

import com.api.logs.model.Log;
import com.api.logs.repository.LogRepository;
import org.springframework.stereotype.Service;

@Service
public class LogService {

    private final LogRepository logRepository;

    public LogService(LogRepository logRepository) {
        this.logRepository = logRepository;
    }

    public Log saveLog(String event, String message){

        Log log = new Log();

        log.setEvent(event);
        log.setMessage(message);

        return this.logRepository.save(log);
    }
}
