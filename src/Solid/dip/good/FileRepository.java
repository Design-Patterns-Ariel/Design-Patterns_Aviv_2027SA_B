package Solid.dip.good;

import Solid.dip.Data;
public class FileRepository implements IRepository {
    public void save(Data data) { System.out.println("File: " + data.content()); }
}
