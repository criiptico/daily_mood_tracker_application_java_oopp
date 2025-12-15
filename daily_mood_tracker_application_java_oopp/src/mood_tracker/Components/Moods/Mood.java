package mood_tracker.Components.Moods;

public interface Mood {
	String mood = null;
	
	public String toString();
	
	public Boolean equals(String mood);
	
	public Boolean equals(Mood mood);
	
}
