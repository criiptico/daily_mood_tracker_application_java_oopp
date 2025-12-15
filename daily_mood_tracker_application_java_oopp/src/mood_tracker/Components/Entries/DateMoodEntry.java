package mood_tracker.Components.Entries;

import java.time.LocalDate;

public class DateMoodEntry extends MoodEntry {
	protected LocalDate date;
	
	public LocalDate getDate() {
		return date;
	}
	
	@Override
	public String toString() {
		return "Date: " + date.getMonthValue() + "/" + date.getDayOfMonth() + "/" + date.getYear() + "\nMood: " + mood.toString() + "\nNote: " + note.toString() + "\n"; 
	}
}
