package com.zorvyn.finance.service;

import com.zorvyn.finance.model.Record;
import com.zorvyn.finance.repository.RecordRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecordService {
    
    private final RecordRepo recordRepository;

    public RecordService(RecordRepo recordRepository) {
        this.recordRepository = recordRepository;
    }

    public List<Record> getAllRecords() {
        return recordRepository.findAll();
    }

    public Optional<Record> getRecordById(Long id) {
        return recordRepository.findById(id);
    }

    public Record createRecord(Record record) {
        recordRepository.save(record);
        return record;
    }

    public void updateRecord(Long id, Record newRecordDetails) {
        Optional<Record> existingRecord = recordRepository.findById(id);
        if (existingRecord.isPresent()) {
            Record toUpdate = existingRecord.get();
            toUpdate.setAmount(newRecordDetails.getAmount());
            toUpdate.setType(newRecordDetails.getType());
            toUpdate.setCategory(newRecordDetails.getCategory());
            toUpdate.setDate(newRecordDetails.getDate());
            toUpdate.setNotes(newRecordDetails.getNotes());
            recordRepository.update(toUpdate);
        } else {
            throw new RuntimeException("Record not found with id: " + id);
        }
    }

    public void deleteRecord(Long id) {
        if(recordRepository.findById(id).isPresent()) {
            recordRepository.delete(id);
            return;
        }
        throw new RuntimeException("Record not found with id: " + id);
    }
}
