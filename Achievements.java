import java.util.ArrayList;
public class Achievements {
	public static ArrayList<Achievements> achievementsList = new ArrayList<>();
	private String name;
	private String description;
	private boolean completed;
	public Achievements() {
		name = "";
		description = "";
		completed = false;
	}
	public Achievements(String Name, String Description, boolean Completed) {
		name = Name;
		description = Description;
		completed = Completed;
		achievementsList.add(this);
	}
	public void changeNameMethod(String changedName) {
		name = changedName;
	}
	public void changeDesMethod(String changedDescription) {
		description = changedDescription;
	}
	public void changeCompletedMethod(boolean changedCompleted) {
		completed = changedCompleted;
	}
	public void changeMethod(String changedName, String changedDescription, boolean changedCompleted) {
		if(!changedName.equalsIgnoreCase("")){
		    name = changedName;
		}
		if(!changedDescription.equalsIgnoreCase("")){
		    description = changedDescription;
		}
		completed = changedCompleted;
	}
	public String getName() {
		return name;
	}
	public String getDescription() {
		return description;
	}
	public boolean getCompleted() {
		return completed;
	}
	public void printThis() {
		System.out.println("Achievement Unlocked: " + this.getName() + "\n" + this.getDescription() + "\nStatus: " + (this.getCompleted() ? "Completed" : "Uncompleted"));
	}
	public static String printAchievement(int index) {
		if (index < 0 || index >= achievementsList.size()) {
			System.out.println("Invalid achievement number.");
			return "";
		}
		return achievementsList.get(index).getName() + "\nDescription: " + achievementsList.get(index).getDescription() + "\nStatus: " + (achievementsList.get(index).getCompleted() ? "Completed" : "Uncompleted");
	}
}