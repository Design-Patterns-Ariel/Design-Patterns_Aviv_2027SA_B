package Solid.dip.bad;

import Solid.dip.Data;

public class SqlRepository {
    public void save(Data data) { System.out.println("SQL: " + data.content()); }
}
