package org.example;

import java.util.ArrayList;
import java.util.List;

public class PatronManager {
    List<Patron> patronList;

    public PatronManager() {
        patronList = new ArrayList<>();
    }

    public void addPatron(Patron patron) {
        patronList.add(patron);
    }
    public void removePatron(Patron patron) {
        patronList.remove(patron);
    }

    public List<Patron> getPatronList() {
        return patronList;
    }

}
