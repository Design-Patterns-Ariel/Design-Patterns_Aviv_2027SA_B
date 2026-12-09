package Solid.dip.good;

import Solid.dip.Data;
public class SqlRepository implements IRepository {
    public void save(Data data) { System.out.println("SQL: " + data.content()); }
}
