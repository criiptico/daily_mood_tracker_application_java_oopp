package mood_tracker.Components.Moods;

public class HappyMood implements Mood{
	String mood = "happy";
	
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
