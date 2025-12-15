package mood_tracker;

import java.time.LocalDate;

import java.util.ArrayList;
import java.util.HashMap;

import mood_tracker.Components.Entries.AutomaticDateMoodEntry;
import mood_tracker.Components.Entries.DateMoodEntry;
import mood_tracker.Components.Entries.ManualDateMoodEntry;
import mood_tracker.Components.Moods.Mood;

public class MoodLog {
	private static MoodLog instance = null;
	private ArrayList<DateMoodEntry> entries;
	
	private MoodLog() {
		entries = new ArrayList< DateMoodEntry>();
	}
	
	public static MoodLog getInstance() {
		if (instance == null) {
			instance = new MoodLog();
			return instance;	
		}
		return instance;
	}
	
	public void appendManualEntry(Integer month, Integer day, Integer year, String mood, String note) {
		entries.add(new ManualDateMoodEntry(month, day, year, mood, note));
	}
	
	public void appendAutomaticEntry(String mood, String note) {
		entries.add(new AutomaticDateMoodEntry(mood, note));
	}
	
	public ArrayList<String> getEntriesByDate(Integer month, Integer day, Integer year){
		ArrayList<String> entriesByDate = new ArrayList<String>();
		
		for (int i = 0; i < entries.size(); i++) {
			if (entries.get(i).getDate() == LocalDate.of(year,  month,  day)) {
				entriesByDate.add(entries.get(i).toString());
			}
		}
		return entriesByDate;
	}
	
	public ArrayList<String> getEntriesByMood(String mood){
		System.out.println("getEntriesByMood()");
		System.out.println("Size of entries " + entries.size());
		ArrayList<String> entriesByMood = new ArrayList<String>();
		mood = mood.toLowerCase();
		
		for (int i = 0; i < entries.size(); i++) {
			if (entries.get(i).getMood().equals(mood)){
				entriesByMood.add(entries.get(i).toString());
			}
		}
		return entriesByMood;
	}
	
	// Assumption: short term is defined as a mood that is held for <= 3 days
	// getShortTermInsight() will return the moods that are held for at most 3 consecutive days or less
	public HashMap<String, Integer> getShortTermInsight(){
		Integer counter = 0;
		HashMap<String, Integer> shortTermInsight = new HashMap<String, Integer>();

		Mood prevMood = entries.get(0).getMood();
		for (int i = 0; i < entries.size(); i++) {
			if (prevMood.equals(entries.get(i).getMood())) {
				counter+=1;
			}
			else {
				if (counter >= 1 && counter <= 3) {
					if (shortTermInsight.containsKey(prevMood.toString())) {
						shortTermInsight.put(prevMood.toString(), shortTermInsight.get(prevMood.toString()) + 1);
					}
					else {
						shortTermInsight.put(prevMood.toString(), 1);
					}
					counter = 1;
					prevMood = entries.get(i).getMood();
				}
			}
		}
		if (counter >= 1 && counter <= 3) {
			if (shortTermInsight.containsKey(prevMood.toString())) {
				shortTermInsight.put(prevMood.toString(), shortTermInsight.get(prevMood.toString()) + 1);
			}
			else {
				shortTermInsight.put(prevMood.toString(), 1);
			}
		}
		
		return shortTermInsight; 
	}
	
	// Assumption: long term is defined as a mood that is held for >= 4 days
	// getLongTermInsight() will return  the moods that are held for at least 4 or more days
	public HashMap<String, Integer> getLongTermInsight(){
		Integer counter = 0;
		HashMap<String, Integer> longTermInsight = new HashMap<String, Integer>();

		Mood prevMood = entries.get(0).getMood();
		for (int i = 0; i < entries.size(); i++) {
			if (prevMood.equals(entries.get(i).getMood())) {
				counter+=1;
			}
			else {
				if (counter >= 4) {
					if (longTermInsight.containsKey(prevMood.toString())) {
						longTermInsight.put(prevMood.toString(), longTermInsight.get(prevMood.toString()) + 1);
					}
					else {
						longTermInsight.put(prevMood.toString(), 1);
					}
					counter = 1;
					prevMood = entries.get(i).getMood();
				}
			}
		}
		if (counter >= 4) {
			if (longTermInsight.containsKey(prevMood.toString())) {
				longTermInsight.put(prevMood.toString(), longTermInsight.get(prevMood.toString()) + 1);
			}
			else {
				longTermInsight.put(prevMood.toString(), 1);
			}
		}
		
		return longTermInsight; 
	}
	
	// Assumption: Mood swings are changes in mood regardless of however long the state of the mood is
	// moodSwingInsight() will display the number of mood swings
	public Integer moodSwingInsight(){
		Integer moodSwings = 1;
		Mood prevMood = null;
		
		for (int i = 0; i < entries.size(); i++) {
			if (!prevMood.equals(entries.get(i).getMood())) {
				moodSwings+=1;
				prevMood = entries.get(i).getMood();
			}
		}
		return moodSwings;
	}
	
}
