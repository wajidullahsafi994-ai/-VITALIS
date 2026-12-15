package repository;

import java.util.ArrayList;
import interfaces.Searchable;

public class HospitalRepository<T extends Searchable> {

    private ArrayList<T> records;

    // Constructor
    public HospitalRepository() {
        records = new ArrayList<>();
    }

    // Add a record
    public void add(T record) {
        records.add(record);
    }

    // Remove a record
    public boolean remove(T record) {
        return records.remove(record);
    }

    // Search records
    public ArrayList<T> search(String keyword) {

        ArrayList<T> results = new ArrayList<>();

        for (T record : records) {

            if (record.search(keyword)) {
                results.add(record);
            }
        }

        return results;
    }

    // Display all records
    public void displayAll() {

        for (T record : records) {
            System.out.println(record);
        }
    }

    // Get all records
    public ArrayList<T> getAll() {
        return new ArrayList<>(records);
    }

    // Count records
    public int count() {
        return records.size();
    }
}