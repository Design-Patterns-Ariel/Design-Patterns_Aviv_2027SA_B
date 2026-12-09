package Solid.dip.good;

import Solid.dip.Data;

public class ReportService {
    private final IRepository repository;
    public ReportService(IRepository repository) { this.repository = repository; }
    public void createReport(Data data) { repository.save(data); }
}
