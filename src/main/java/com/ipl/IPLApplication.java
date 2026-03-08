package com.ipl;

import com.ipl.service.ETLService;

public class IPLApplication {

    public static void main(String[] args) {

        ETLService etlService = new ETLService();
        etlService.runETL();
    }
}