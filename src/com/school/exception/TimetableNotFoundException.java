
	package com.school.exception;

	/**
	 * Custom exception thrown when a Timetable is not found by ID.
	 */
	public class TimetableNotFoundException extends Exception {
	    public TimetableNotFoundException(String message) {
	        super(message);
	    }
	}


