package com.school.controller;

	import com.school.model.Timetable;
	import com.school.service.TimetableService;
	import com.school.service.TimetableServiceImpl;
	import com.school.exception.TimetableNotFoundException;
	import java.util.Scanner;

	/**
	 * Controller class to interact with the user.
	 * Handles console input and calls Service methods.
	 */
	public class TimetableController {
	    public static void main(String[] args) {
	        TimetableService service = new TimetableServiceImpl();
	        Scanner sc = new Scanner(System.in);

	        while(true) {
	            System.out.println("\n===== Timetable Management =====");
	            System.out.println("1. Add Timetable  2. View All  3. View By ID  4. Update  5. Delete  6. Exit");
	            System.out.print("Enter choice: ");
	            int choice = sc.nextInt();
	            sc.nextLine(); // consume newline

	            try {
	                switch(choice) {
	                    case 1: // Add timetable
	                        System.out.print("Enter ID: ");
	                        int id = sc.nextInt(); sc.nextLine();
	                        System.out.print("Enter Day: ");
	                        String day = sc.nextLine();
	                        System.out.print("Enter Subject: ");
	                        String subject = sc.nextLine();
	                        System.out.print("Enter Teacher: ");
	                        String teacher = sc.nextLine();
	                        System.out.print("Enter Time: ");
	                        String time = sc.nextLine();
	                        service.addTimetable(new Timetable(id, day, subject, teacher, time));
	                        break;

	                    case 2: // View all timetables
	                        System.out.println("\nAll Timetables:");
	                        service.getAllTimetables().forEach(System.out::println);
	                        break;

	                    case 3: // View timetable by ID
	                        System.out.print("Enter ID: ");
	                        System.out.println(service.getTimetableById(sc.nextInt()));
	                        break;

	                    case 4: // Update timetable
	                        System.out.print("Enter ID to update: ");
	                        int updateId = sc.nextInt(); sc.nextLine();
	                        System.out.print("Enter new Day: ");
	                        String newDay = sc.nextLine();
	                        System.out.print("Enter new Subject: ");
	                        String newSubject = sc.nextLine();
	                        System.out.print("Enter new Teacher: ");
	                        String newTeacher = sc.nextLine();
	                        System.out.print("Enter new Time: ");
	                        String newTime = sc.nextLine();
	                        service.updateTimetable(new Timetable(updateId, newDay, newSubject, newTeacher, newTime));
	                        break;

	                    case 5: // Delete timetable
	                        System.out.print("Enter ID to delete: ");
	                        service.deleteTimetable(sc.nextInt());
	                        break;

	                    case 6: // Exit
	                        System.out.println("Exiting...");
	                        sc.close();
	                        System.exit(0);

	                    default:
	                        System.out.println("Invalid choice! Please enter 1-6.");
	                }
	            } catch (TimetableNotFoundException e) {
	                System.out.println("Error: " + e.getMessage());
	            }
	        }
	    }
	}



