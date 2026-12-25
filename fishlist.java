import java.util.*;
public class fishlist {
	public static ArrayList<String> caughtFishNames = new ArrayList<>();

	public static ArrayList<String> fish = new ArrayList<>();

	static {
		fish.add("Salmon");
		fish.add("Tuna");
		fish.add("Cod");
		fish.add("Haddock");
		fish.add("Trout");
		fish.add("Bass");
		fish.add("Catfish");
		fish.add("Snapper");
		fish.add("Halibut");
		fish.add("Mackerel");

		fish.add("Sardine");
		fish.add("Anchovy");
		fish.add("Swordfish");
		fish.add("Marlin");
		fish.add("Grouper");
		fish.add("Flounder");
		fish.add("Sole");
		fish.add("Perch");
		fish.add("Pike");
		fish.add("Carp");

		fish.add("Bluefish");
		fish.add("Barracuda");
		fish.add("Wahoo");
		fish.add("Tilapia");
		fish.add("Rockfish");
		fish.add("Pollock");
		fish.add("Lingcod");
		fish.add("Amberjack");
		fish.add("Yellowtail");
		fish.add("Bonito");

		fish.add("Herring");
		fish.add("Smelt");
		fish.add("Eel");
		fish.add("Sturgeon");
		fish.add("Drum");
		fish.add("Sheepshead");
		fish.add("Butterfish");
		fish.add("Whitefish");
		fish.add("Blackfish");
		fish.add("Triggerfish");

		fish.add("Mahimahi");
		fish.add("Redfish");
		fish.add("Bluefin Tuna");
		fish.add("Yellowfin Tuna");
		fish.add("Kingfish");
		fish.add("Tilefish");
		fish.add("Ocean Perch");
		fish.add("Silver Carp");
		fish.add("Zander");
		fish.add("Arctic Char");
	}



	public static ArrayList<Double> prices = new ArrayList<>();

	static {
		prices.add(12.99);
		prices.add(14.49);
		prices.add(9.99);
		prices.add(10.49);
		prices.add(11.29);
		prices.add(8.99);
		prices.add(7.49);
		prices.add(13.99);
		prices.add(18.99);
		prices.add(6.99);

		prices.add(4.99);
		prices.add(3.49);
		prices.add(19.99);
		prices.add(22.99);
		prices.add(15.49);
		prices.add(9.49);
		prices.add(8.79);
		prices.add(6.49);
		prices.add(7.99);
		prices.add(5.99);

		prices.add(12.49);
		prices.add(17.99);
		prices.add(16.49);
		prices.add(5.49);
		prices.add(11.99);
		prices.add(8.49);
		prices.add(10.99);
		prices.add(14.99);
		prices.add(13.49);
		prices.add(9.49);

		prices.add(4.79);
		prices.add(3.99);
		prices.add(12.29);
		prices.add(24.99);
		prices.add(7.29);
		prices.add(8.59);
		prices.add(6.29);
		prices.add(9.99);
		prices.add(10.49);
		prices.add(11.49);

		prices.add(15.99);
		prices.add(12.79);
		prices.add(29.99);
		prices.add(27.49);
		prices.add(18.49);
		prices.add(14.29);
		prices.add(9.79);
		prices.add(6.99);
		prices.add(8.49);
		prices.add(13.29);
	}


	public static String getRan() {
		int ran = (int) (Math.random() * 50);
		while(fishingPole.currentBaitName.equalsIgnoreCase("Fish bait: Chicken Nuggets") && ((prices.get(ran) < 12.98 && Math.random() < .579) || (prices.get(ran) < 9.01 && Math.random() < .700))){
		    System.out.println("Bait BEING Bait...\nOG fish caught: " + fish.get(ran) + "" + prices.get(ran));
		    ran = (int) (Math.random() * 50);
		}
		while(fishingPole.currentBaitName.equalsIgnoreCase("Fish bait: Worms") && prices.get(ran) < 10.00 && Math.random() < .500){
		    System.out.println("Bait being Bait...\nOG fish caught: " + fish.get(ran) + "" + prices.get(ran));
		    ran = (int) (Math.random() * 50);
		}
		return (fishingPole.currentBaitName.equalsIgnoreCase("Fish bait: Worms") ? (Math.random() < .255) : (fishingPole.currentBaitName.equalsIgnoreCase("Fish bait: Chicken Nuggets") ? Math.random() < .400 : Math.random() < .155)) ? "Rare " + fish.get(ran) + "" + (prices.get(ran) + 20.00) : (fishingPole.name.equalsIgnoreCase("???") && Math.random() > .500) ? "Gliched " + fish.get(ran) + "" + prices.get(ran) : "" + fish.get(ran) + "" + prices.get(ran);
	}
	public static void addCaughtFishName(String fishName) {
		caughtFishNames.add(fishName);
	}
	public static String getcaughtFishName() {
		return caughtFishNames.toString();
	}
	public static String getFishPrice(String fishName) {
		return fishName + "'s selling price is " + prices.get(fish.indexOf(fishName));
	}
	public static String getCaughtFishList() {
		String r = "";
		int counter = 0;
		for(int i = 0; i < caughtFishNames.size(); i = i + 1) {
			counter = 0;
			if(!r.contains(caughtFishNames.get(i))) {
				r += caughtFishNames.get(i) + ": ";
				for(int k = 0; k < caughtFishNames.size(); k = k + 1) {
					if(caughtFishNames.get(i).equals(caughtFishNames.get(k))) {
						counter = counter + 1;
					}
				}
				r += counter + "\n";
			}
		}
		return r;
	}
}