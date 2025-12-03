
	package com.school.dao;

	import java.util.List;
	import com.school.model.Timetable;
	import com.school.exception.TimetableNotFoundException;

	/**
	 * Data Access Object Interface for Timetable.
	 * Defines standard CRUD operations.
	 */
	public interface TimetableDao {
	    void save(Timetable timetable);  // Create or add new timetable
	    List<Timetable> findAll();       // Read all timetables
	    Timetable findById(int id) throws TimetableNotFoundException; // Read by ID
	    Timetable update(Timetable timetable) throws TimetableNotFoundException; // Update timetable
	    void deleteById(int id) throws TimetableNotFoundException; // Delete timetable by ID
	}



