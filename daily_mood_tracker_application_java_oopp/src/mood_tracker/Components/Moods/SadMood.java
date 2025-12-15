package mood_tracker.Components.Moods;

public class SadMood implements Mood {
	String mood = "sad";
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return mood;
	}
	
	@Override
	public Boolean equals(String mood) {
		// TODO Auto-generated method stub
		return this.mood == mood;
	}

	@Override
	public Boolean equals(Mood mood) {
		// TODO Auto-generated method stub
		return this.mood == mood.toString();
	}
}
