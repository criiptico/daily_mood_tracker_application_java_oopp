package mood_tracker.Components.Entries;

import java.time.LocalDate;

import mood_tracker.Components.Moods.*;
import mood_tracker.Components.Notes.Note;

public class ManualDateMoodEntry extends DateMoodEntry {
	
	public ManualDateMoodEntry(Integer month, Integer day, Integer year, String mood, String note) {
		this.date = LocalDate.of(year, month, day);
		
		if (mood == "happy") {
			this.mood = new HappyMood();
		}
		else if (mood == "sad") {
			this.mood = new SadMood();
		}
		else if (mood == "mad") {
			this.mood = new MadMood();
		}
		
		this.note = new Note(note);
	}
}
