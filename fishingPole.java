public class fishingPole {

	public static String name = "Beginner Rod";
	public static String currentBaitName = "";
	public static String boughtPoles = "Beginner Rod";
	public static int lakeUnlocked = 1;
	public static int catchCounter = 0;
	public static int rareCatchCounter = 0;
	public static int glichedCatchCounter = 0;
	public static double mysticBonus = 0.0;
	public static double permanentBoost = 0.0;
	public static Achievements achFirstFish = new Achievements("First Catch", "Catch your very first fish!", false);
    public static Achievements achRich = new Achievements("Deep Pockets", "Amass a bank balance of $1,000!", false);
    public static Achievements achGlitch = new Achievements("Breaking Reality", "Encounter an error unknown species.", false);
    public static Achievements achSecretRod = new Achievements("The Whispering Rod", "Equip the ??? rod.", false);
    public static Achievements rareCatchCounterAchievement = new Achievements();
    public static Achievements glichedCatchCounterAchievement = new Achievements();
    public static Achievements equipFirstRod = new Achievements("The beggining of an empire", "Equip your first Rod", false);
    public static Achievements boughtFirstItem = new Achievements("Be a consumer, like everyone else", "Buy your first item from the shop", false);
    
	public static void FishingPole(String poleName) {
		poleName = name;
		if(poleName.equalsIgnoreCase("Traveler Rod")) {
			boughtPoles += poleName;
			lakeUnlocked = 2;
		}
		else if(poleName.equalsIgnoreCase("Fortune Rod")) {
			boughtPoles += poleName;
			lakeUnlocked = 3;
		}
		else if(poleName.equalsIgnoreCase("Mystic Rod")) {
			boughtPoles += poleName;
			lakeUnlocked = 4;
		}
		else if(poleName.equalsIgnoreCase("Legend Rod")) {
			boughtPoles += poleName;
			lakeUnlocked = 5;
		}
	}

	public static double applyBonus(String fishName, double basePrice) {

		double price = basePrice;

		switch (name) {

		case "Beginner Rod":

			break;

		case "Traveler Rod":
			if (catchCounter % 3 == 0) {
				price *= 1.5;
			}
			break;

		case "Fortune Rod":
			if (Math.random() < 0.20) {
				price *= 2;
			}
			break;

		case "Mystic Rod":
			mysticBonus = Math.min(mysticBonus + 0.10, 1.0);
			price *= (1 + mysticBonus);
			break;

		case "Legend Rod":
			if (fishName.contains("Rare")) {
				permanentBoost += 0.25;
			}
			price *= (1 + permanentBoost);
			break;
		case "???":
			if (fishName.contains("Rare")) {
				permanentBoost += 0.30;
			}
			else if(fishName.contains("Gliched")){
			    permanentBoost += 0.40;
			    price += 100;
			}
			price *= (1 + permanentBoost);
			break;
		}
		Bank.addMoneys(price);
		if(achRich.getCompleted() != true && Bank.getMoneys() >= 1000.00){
			achRich.changeCompletedMethod(true);
			achRich.printThis();
			System.out.println("+ $30.00");
			Bank.addMoneys(30);
		}
		fishlist.addCaughtFishName(fishName);
		catchCounter++;
		return price;
	}

	public static int getLakeUnlocked() {
		return lakeUnlocked;
	}

	public static String getName() {
		return name;
	}
	public static void setAchievementObjects(){
	    switch(rareCatchCounterAchievement.getName()){
	        case "": if(rareCatchCounter > 0) { rareCatchCounterAchievement.changeMethod("RIs This Rare?...R", "Catch your first Rare fish", true); }
	        break;
	        
	        case "RIs This Rare?...R": System.out.println("setAchievementObjects: RIs tthisRare?...R == " + rareCatchCounterAchievement.getName()); if(rareCatchCounter >= 25) { rareCatchCounterAchievement.changeMethod("RWow...Thats RareR", "Catch 25 Rare fish", true); }
	        break;
	        
	        case "RWow...Thats RareR": if(rareCatchCounter >= 100) { rareCatchCounterAchievement.changeMethod("RDANG!!! BOY!R", "Catch 100 Rare fish", true); }
	        break;
	        
	        default: 
	        break;
	    }
	    switch(glichedCatchCounterAchievement.getName()){
	        case "": if(glichedCatchCounter > 0) { glichedCatchCounterAchievement.changeMethod("GWhat The Heck Is This!? creepy...G", "Catch your first Gliched fish", true); }
	        break;
	        
	        case "What The Heck Is This!? creepy...": if(glichedCatchCounter >= 25) { glichedCatchCounterAchievement.changeMethod("GOkay. how did these fish get like this?G", "Catch 25 Gliched fish", true); }
	        break;
	        
	        case "Okay. how did these fish get like this?": if(glichedCatchCounter >= 100) { glichedCatchCounterAchievement.changeMethod("Gwhat, is, life......G", "Catch 100 Gliched fish", true); }
	        break;
	        
	        default:
	        break;
	    }
	}
}
