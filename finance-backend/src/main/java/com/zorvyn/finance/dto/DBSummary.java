package com.zorvyn.finance.dto;

import java.math.BigDecimal;

public class DBSummary {
    private BigDecimal totalIncome;
    private BigDecimal totalExpense;
    private BigDecimal netBalance;

    public DBSummary(BigDecimal totalIncome, BigDecimal totalExpense) {
        this.totalIncome = totalIncome != null ? totalIncome : BigDecimal.ZERO;
        this.totalExpense = totalExpense != null ? totalExpense : BigDecimal.ZERO;
        this.netBalance = this.totalIncome.subtract(this.totalExpense);
    }

    public BigDecimal getTotalIncome() { 
    	return totalIncome;
    	}
    public void setTotalIncome(BigDecimal totalIncome) { 
    	this.totalIncome = totalIncome;
    	}

    public BigDecimal getTotalExpense() {
    	return totalExpense;
    	}
    public void setTotalExpense(BigDecimal totalExpense) { 
    	this.totalExpense = totalExpense;
    	}

    public BigDecimal getNetBalance() { 
    	return netBalance; 
    	}
    public void setNetBalance(BigDecimal netBalance) { 
    	this.netBalance = netBalance;
    	}
}
