package com.zorvyn.finance.service;

import com.zorvyn.finance.dto.DBSummary;
import com.zorvyn.finance.repository.RecordRepo;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class DBService {
    
    private final RecordRepo recordRepository;

    public DBService(RecordRepo recordRepository) {
        this.recordRepository = recordRepository;
    }

    public DBSummary getDashboardSummary() {
        BigDecimal income = recordRepository.getTotalAmountByType("INCOME");
        BigDecimal expense = recordRepository.getTotalAmountByType("EXPENSE");
        return new DBSummary(income, expense);
    }
}
