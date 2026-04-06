package com.zorvyn.finance.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Record {
    private Long id;
    private BigDecimal amount;
    private String type;
    private String category;
    private LocalDate date;
    private String notes;

   
    public Record() {}

    public Record(Long id, BigDecimal amount, String type, String category, LocalDate date, String notes) {
        this.id = id;
        this.amount = amount;
        this.type = type;
        this.category = category;
        this.date = date;
        this.notes = notes;
    }

  
    public Long getId() { 
    	return id; 
    	}
    public void setId(Long id) { 
    	this.id = id; 
    	}

    public BigDecimal getAmount() { 
    	return amount; 
    	}
    public void setAmount(BigDecimal amount) { 
    	this.amount = amount;
    	}

    public String getType() { 
    	return type; 
    	}
    public void setType(String type) {
    	this.type = type; 
    	
    }

    public String getCategory() {
    	return category; 
    	}
    public void setCategory(String category) {
    	this.category = category; 
    	}

    public LocalDate getDate() {
    	return date; 
    	}
    public void setDate(LocalDate date) {
    	this.date = date; 
    	}

    public String getNotes() {
    	return notes;
    	}
    public void setNotes(String notes) { 
    	this.notes = notes; 
    	}
}
