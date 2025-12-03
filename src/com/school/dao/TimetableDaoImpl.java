package com.school.dao;

	import com.school.dao.TimetableDao;
	import com.school.model.Timetable;
	import com.school.exception.TimetableNotFoundException;
	import java.util.ArrayList;
	import java.util.List;

	/**
	 * Implementation of TimetableDao using in-memory List.
	 */
	public class TimetableDaoImpl implements TimetableDao {

	    // In-memory storage for Timetables
	    private List<Timetable> timetables = new ArrayList<>();

	    // Save a new timetable
	    @Override
	    public void save(Timetable timetable) {
	        timetables.add(timetable);
	        System.out.println("Timetable added: " + timetable);
	    }

	    // Return all timetables
	    @Override
	    public List<Timetable> findAll() {
	        return timetables;
	    }

	    // Find a timetable by ID
	    @Override
	    public Timetable findById(int id) throws TimetableNotFoundException {
	        for (Timetable t : timetables) {
	            if (t.getId() == id) return t;
	        }
	        // Throw exception if not found
	        throw new TimetableNotFoundException("Timetable with ID " + id + " not found.");
	    }

	    // Update a timetable
	    @Override
	    public Timetable update(Timetable timetable) throws TimetableNotFoundException {
	        for (int i = 0; i < timetables.size(); i++) {
	            if (timetables.get(i).getId() == timetable.getId()) {
	                timetables.set(i, timetable); // Replace old timetable
	                System.out.println("Timetable updated: " + timetable);
	                return timetable;
	            }
	        }
	        throw new TimetableNotFoundException("Timetable with ID " + timetable.getId() + " not found.");
	    }

	    // Delete a timetable by ID
	    @Override
	    public void deleteById(int id) throws TimetableNotFoundException {
	        for (int i = 0; i < timetables.size(); i++) {
	            if (timetables.get(i).getId() == id) {
	                System.out.println("Timetable deleted: " + timetables.get(i));
	                timetables.remove(i); // Remove from list
	                return;
	            }
	        }
	        throw new TimetableNotFoundException("Timetable with ID " + id + " not found.");
	    }
	}



