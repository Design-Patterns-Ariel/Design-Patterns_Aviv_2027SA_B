package Solid.dip.bad;

import Solid.dip.Data;

public class ReportService {
    private final SqlRepository repository = new SqlRepository();
    public void createReport(Data data) { repository.save(data); }
}
