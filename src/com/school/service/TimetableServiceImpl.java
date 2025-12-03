package com.school.service;

	import com.school.dao.TimetableDao;
	import com.school.dao.TimetableDaoImpl;
	import com.school.model.Timetable;
	import com.school.service.TimetableService;
	import com.school.exception.TimetableNotFoundException;
	import java.util.List;

	/**
	 * Implementation of TimetableService.
	 * Calls DAO methods and contains optional business logic.
	 */
	public class TimetableServiceImpl implements TimetableService {

	    TimetableDao dao = new TimetableDaoImpl(); // DAO object

	    @Override
	    public void addTimetable(Timetable t) {
	        dao.save(t);
	    }

	    @Override
	    public List<Timetable> getAllTimetables() {
	        return dao.findAll();
	    }

	    @Override
	    public Timetable getTimetableById(int id) throws TimetableNotFoundException {
	        return dao.findById(id);
	    }

	    @Override
	    public Timetable updateTimetable(Timetable t) throws TimetableNotFoundException {
	        return dao.update(t);
	    }

	    @Override
	    public void deleteTimetable(int id) throws TimetableNotFoundException {
	        dao.deleteById(id);
	    }
	}



