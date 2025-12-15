package daily_mood_tracker_application_java_oopp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import mood_tracker.MoodLog;

public class Main {
	
	static MoodLog moodLog = MoodLog.getInstance();
	static Scanner scanner = new Scanner(System.in);
	
	public static HashMap<String, Integer> promptDate() {
		System.out.print("Enter the month as MM\n-> ");
		Integer month = scanner.nextInt();
		scanner.nextLine();
		
		System.out.print("Enter the day as DD\n-> ");
		Integer day = scanner.nextInt();
		scanner.nextLine();
		
		System.out.print("Enter the year as YYYY\n-> ");
		Integer year = scanner.nextInt();
		scanner.nextLine();
		
		HashMap<String, Integer> date = new HashMap<String, Integer>();
		date.put("month", month);
		date.put("day", day);
		date.put("year", year);
		
		return date;
	}
	
	public static String promptMood() {
		System.out.print("Enter a mood:\n1. Happy\n2. Sad\n3. Mad\n-> ");
		
		Integer input = scanner.nextInt();
		scanner.nextLine();
		
		if (input == 1) {
			return "happy";
		}
		else if (input == 2) {
			return "sad";
		}
		else if (input == 3) {
			return "mad";
		}
		else {
			System.out.println("Pick 1, 2, or 3.\nSent to start..");
			return null;
		}
	}
	
	public static String  promptNote() {
		System.out.println("Enter a note for this log:\n-> ");
		String note = scanner.nextLine();
		
		return note;
	}
	
	public static void logMood() {
		System.out.println("--- Log a mood ---");
		System.out.print("How do you want to log your date?\n1. Today's date\n2. Custom Date\n-> ");
		
		Integer dateMethod = scanner.nextInt();
		scanner.nextLine();
		
		HashMap<String, Integer> date = null;
		String mood = null;
		String note = null;
		
		if (dateMethod == 1) {
			mood = promptMood();
			note = promptNote();
			
			moodLog.appendAutomaticEntry(mood, note);
		}
		else if (dateMethod == 2) {
			date = promptDate();
			mood = promptMood();
			note = promptNote();
			
			moodLog.appendManualEntry(date.get("month"), date.get("day"), date.get("year"), mood, note);
		}
		else {
			System.out.println("Pick 1 or 2.\nSent to start..");
		}		
	}
	
	public static void viewByDate() {
		System.out.println("--- View By Date---");
		HashMap<String, Integer> date = promptDate();
		ArrayList<String> entries = moodLog.getEntriesByDate(date.get("month"), date.get("day"), date.get("year"));
		
		for (String entry : entries) {
			System.out.println(entry);
		}
	}
	
	public static void viewByMood() {
		System.out.println("--- View By Mood ---");
		String mood = promptMood();
		ArrayList<String> entries = moodLog.getEntriesByMood(mood);
		
		for (String entry : entries) {
			System.out.println(entry);
		}
	}
	
	public static void shortTermInsight() {
		System.out.println("--- Short Term Insight ---");
		System.out.println("Note: Moods that are held for at most or less than 3 days..");
		HashMap<String, Integer> moodInsight = moodLog.getShortTermInsight();
		
		for (String key: moodInsight.keySet()) {
			System.out.println(key + ": " + moodInsight.get(key));
		}		
	}
	
	public static void longTermInsight() {
		System.out.println("--- Long Term Insight ---");
		System.out.println("Note: Moods that are held for at least 4 or more days..");
		HashMap<String, Integer> moodInsight = moodLog.getLongTermInsight();
		
		for (String key: moodInsight.keySet()) {
			System.out.println(key + ": " + moodInsight.get(key));
		}		
	}
	
	public static void moodSwingInsight() {
		System.out.println("--- Mood Swing Insight ---");
		System.out.println("Note: Mood swings are any changes in mood..");
		
		Integer moodSwings = moodLog.moodSwingInsight();
		System.out.println("Mood Swings: " + moodSwings);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Welcome to Mood Tracker!\r\n" + "Log your daily mood to get insight on your short-term and long-term moods and mood swings.");
		System.out.print("Enter a number from below to execute that function\r\n"
				+ "0. Exit\r\n"
				+ "1. Log a mood\r\n"
				+ "2. View by date\r\n"
				+ "3. View by mood\r\n"
				+ "4. Short-term insight\r\n"
				+ "5. Long-term insight\r\n"
				+ "6. Mood swing insight\r\n"
				+ "-> ");
		Integer taskNum = scanner.nextInt();
		scanner.nextLine();
		
		while (taskNum != 0) {
			if (taskNum == 1) {
				logMood();
			}
			else if (taskNum == 2) {
				viewByDate();
			}
			else if (taskNum == 3) {
				viewByMood();
			}
			else if (taskNum == 4) {
				shortTermInsight();
			}
			else if (taskNum == 5) {
				longTermInsight();
			}
			else if (taskNum == 6) {
				moodSwingInsight();
			}
			System.out.print("Enter a number from below to execute that function\r\n"
					+ "0. Exit\r\n"
					+ "1. Log a mood\r\n"
					+ "2. View by date\r\n"
					+ "3. View by mood\r\n"
					+ "4. Short-term insight\r\n"
					+ "5. Long-term insight\r\n"
					+ "6. Mood swing insight\r\n"
					+ "-> ");
			taskNum = scanner.nextInt();
			scanner.nextLine();
		}
	}

}
