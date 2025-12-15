package mood_tracker.Components.Entries;

import mood_tracker.Components.Moods.HappyMood;
import mood_tracker.Components.Moods.MadMood;
import mood_tracker.Components.Moods.Mood;
import mood_tracker.Components.Moods.SadMood;
import mood_tracker.Components.Notes.Note;

public class MoodEntry {
	protected Mood mood;
	protected Note note ;	
	
	public MoodEntry() {
		
	}
	
	public MoodEntry(String mood, String note) {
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
	
	public Mood getMood() {
		return mood;
	}
	
	public Note getNote() {
		return note;
	}
	
	public String toString() {
		return "\nMood: " + mood.toString() + "\nNote: " + note.toString() + "\n"; 
	}
	
	
}
