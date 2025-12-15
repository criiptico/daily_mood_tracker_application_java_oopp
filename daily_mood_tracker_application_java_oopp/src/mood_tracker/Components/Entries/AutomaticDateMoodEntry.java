package mood_tracker.Components.Entries;

import java.time.LocalDate;

import mood_tracker.Components.Moods.*;
import mood_tracker.Components.Notes.Note;

public class AutomaticDateMoodEntry extends DateMoodEntry{
	
	public AutomaticDateMoodEntry(String mood, String note) {
		this.date = LocalDate.now();
		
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
