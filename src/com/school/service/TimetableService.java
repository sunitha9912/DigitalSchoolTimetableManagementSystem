package com.school.service;

	import com.school.model.Timetable;
	import com.school.exception.TimetableNotFoundException;
	import java.util.List;

	/**
	 * Service layer interface for Timetable.
	 * Contains business logic methods between Controller and DAO.
	 */
	public interface TimetableService {
	    void addTimetable(Timetable t); // Add timetable
	    List<Timetable> getAllTimetables(); // Get all timetables
	    Timetable getTimetableById(int id) throws TimetableNotFoundException; // Get by ID
	    Timetable updateTimetable(Timetable t) throws TimetableNotFoundException; // Update timetable
	    void deleteTimetable(int id) throws TimetableNotFoundException; // Delete timetable
	}



