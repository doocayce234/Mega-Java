import java.util.*;
public class shop {
	public static ArrayList<String> poles = new ArrayList<>();
	public static int letterUpgrade = 0;
	public static int o = 0;
	public static Scanner input = new Scanner(System.in);
	static {
		poles.add("Beginner Rod");
		poles.add("Traveler Rod");
		poles.add("Fortune Rod");
		poles.add("Mystic Rod");
		poles.add("Legend Rod");
		poles.add("3 Letter word Upgrade");
		poles.add("1 Letter word Upgrade");
		poles.add("Fish bait: Worms");
		poles.add("Fish bait: Chicken Nuggets");
	}
	public static void printShop() {
		String print = "";
		int i = 0;
		for(i = 0; i < poles.size(); i = i + 1) {
			if(fishingPole.boughtPoles.contains(poles.get(i))) {
				print += (i + 1) + ". " + poles.get(i) + "(Bought)\n";
			}
			else {
				print += (i + 1) + ". " + poles.get(i) + "\n";
			}
		}
		int exit = (i + 1);
		System.out.println(print + exit + ". Return to menu");
		String sel = input.nextLine();
		if(sel.equalsIgnoreCase("1")) {
			do {
				System.out.println("You alrady have Beginner Rod, would you like to Equip It?(y/n)");
				sel = input.nextLine();
				if(sel.equalsIgnoreCase("y")) {
					fishingPole.name = "Beginner Rod";
					System.out.println("Equipped!");
				}
				else if(sel.equalsIgnoreCase("n")) {
					System.out.println("Not Equipped!");
				}
			}
			while(!sel.equalsIgnoreCase("y") && !sel.equalsIgnoreCase("n"));
		}
		else if(sel.equalsIgnoreCase("2") && fishingPole.boughtPoles.contains("Traveler Rod")) {
			do {
				System.out.println("You alrady have Traveler Rod, would you like to Equip It?(y/n)");
				sel = input.nextLine();
				if(sel.equalsIgnoreCase("y")) {
					fishingPole.name = "Traveler Rod";
					System.out.println("Equipped!");
				}
				else if(sel.equalsIgnoreCase("n")) {
					System.out.println("Not Equipped!");
				}
			}
			while(!sel.equalsIgnoreCase("y") && !sel.equalsIgnoreCase("n"));
		}
		else if(sel.equalsIgnoreCase("2")) {
			do {
				System.out.println("Would you like to buy the Traveler Rod for $200.00?(y/n)");
				sel = input.nextLine();
				if(sel.equalsIgnoreCase("y")) {
					if(Bank.bank < 200.00) {
						System.out.println("You cant aford this item.");
					}
					else {
						fishingPole.name = "Traveler Rod";
						fishingPole.boughtPoles += "Traveler Rod";
						Bank.subMoneys(200.00);
						System.out.println("Equipped!");
						fish.secret();
					}
				}
				else if(sel.equalsIgnoreCase("n")) {
					System.out.println("Not Equipped!");
				}
			}
			while(!sel.equalsIgnoreCase("y") && !sel.equalsIgnoreCase("n"));
		}
		else if(sel.equalsIgnoreCase("3") && fishingPole.boughtPoles.contains("Fortune Rod")) {
			do {
				System.out.println("You alrady have Fortune Rod, would you like to Equip It?(y/n)");
				sel = input.nextLine();
				if(sel.equalsIgnoreCase("y")) {
					fishingPole.name = "Fortune Rod";
					System.out.println("Equipped!");
				}
				else if(sel.equalsIgnoreCase("n")) {
					System.out.println("Not Equipped!");
				}
			}
			while(!sel.equalsIgnoreCase("y") && !sel.equalsIgnoreCase("n"));
		}
		else if(sel.equalsIgnoreCase("3")) {
			do {
				System.out.println("Would you like to buy the Fortune Rod for $500.00?(y/n)");
				sel = input.nextLine();
				if(sel.equalsIgnoreCase("y")) {
					if(Bank.bank < 500.00) {
						System.out.println("You cant aford this item.");
					}
					else {
						fishingPole.name = "Fortune Rod";
						fishingPole.boughtPoles += "Fortune Rod";
						Bank.subMoneys(500.00);
						System.out.println("Equipped!");
						fish.secret();
					}
				}
				else if(sel.equalsIgnoreCase("n")) {
					System.out.println("Not Equipped!");
				}
			}
			while(!sel.equalsIgnoreCase("y") && !sel.equalsIgnoreCase("n"));
		}
		else if(sel.equalsIgnoreCase("4") && fishingPole.boughtPoles.contains("Mystic Rod")) {
			do {
				System.out.println("You alrady have Mystic Rod, would you like to Equip It?(y/n)");
				sel = input.nextLine();
				if(sel.equalsIgnoreCase("y")) {
					fishingPole.name = "Mystic Rod";
					System.out.println("Equipped!");
				}
				else if(sel.equalsIgnoreCase("n")) {
					System.out.println("Not Equipped!");
				}
			}
			while(!sel.equalsIgnoreCase("y") && !sel.equalsIgnoreCase("n"));
		}
		else if(sel.equalsIgnoreCase("4")) {
			do {
				System.out.println("Would you like to buy the Mystic Rod for $1500.00?(y/n)");
				sel = input.nextLine();
				if(sel.equalsIgnoreCase("y")) {
					if(Bank.bank < 1500.00) {
						System.out.println("You cant aford this item.");
					}
					else {
						fishingPole.name = "Mystic Rod";
						fishingPole.boughtPoles += "Mystic Rod";
						Bank.subMoneys(1500.00);
						System.out.println("Equipped!");
						fish.secret();
					}
				}
				else if(sel.equalsIgnoreCase("n")) {
					System.out.println("Not Equipped!");
				}
			}
			while(!sel.equalsIgnoreCase("y") && !sel.equalsIgnoreCase("n"));
		}
		else if(sel.equalsIgnoreCase("5") && fishingPole.boughtPoles.contains("Legend Rod")) {
			do {
				System.out.println("You alrady have Legend Rod, would you like to Equip It?(y/n)");
				sel = input.nextLine();
				if(sel.equalsIgnoreCase("y")) {
					fishingPole.name = "Legend Rod";
					System.out.println("Equipped!");
				}
				else if(sel.equalsIgnoreCase("n")) {
					System.out.println("Not Equipped!");
				}
			}
			while(!sel.equalsIgnoreCase("y") && !sel.equalsIgnoreCase("n"));
		}
		else if(sel.equalsIgnoreCase("5")) {
			do {
				System.out.println("Would you like to buy the Legend Rod for $3000.00?(y/n)");
				sel = input.nextLine();
				if(sel.equalsIgnoreCase("y")) {
					if(Bank.bank < 3000.00) {
						System.out.println("You cant aford this item.");
					}
					else {
						fishingPole.name = "Legend Rod";
						fishingPole.boughtPoles += "Legend Rod";
						Bank.subMoneys(3000.00);
						System.out.println("Equipped!");
						fish.secret();
					}
				}
				else if(sel.equalsIgnoreCase("n")) {
					System.out.println("Not Equipped!");
				}
			}
			while(!sel.equalsIgnoreCase("y") && !sel.equalsIgnoreCase("n"));
		}
		else if(sel.equalsIgnoreCase("6") && fishingPole.boughtPoles.contains("3 Letter word Upgrade")) {
			do {
				System.out.println("You alrady have 3 Letter word Upgrade, would you like to Equip It?(y/n)");
				sel = input.nextLine();
				if(sel.equalsIgnoreCase("y")) {
					letterUpgrade = 2;
					System.out.println("Equipped!");
				}
				else if(sel.equalsIgnoreCase("n")) {
					System.out.println("Not Equipped!");
				}
			}
			while(!sel.equalsIgnoreCase("y") && !sel.equalsIgnoreCase("n"));
		}
		else if(sel.equalsIgnoreCase("6")) {
			do {
				System.out.println("Would you like to buy the 3 Letter word Upgrade for $1000.00?(y/n)");
				sel = input.nextLine();
				if(sel.equalsIgnoreCase("y")) {
					if(Bank.bank < 1000.00) {
						System.out.println("You cant aford this item.");
					}
					else {
						letterUpgrade = 2;
						fishingPole.boughtPoles += "3 Letter word Upgrade";
						Bank.subMoneys(1000.00);
						System.out.println("Equipped!");
					}
				}
				else if(sel.equalsIgnoreCase("n")) {
					System.out.println("Not Equipped!");
				}
			}
			while(!sel.equalsIgnoreCase("y") && !sel.equalsIgnoreCase("n"));
		}
		else if(sel.equalsIgnoreCase("7") && fishingPole.boughtPoles.contains("1 Letter word Upgrade")) {
			do {
				System.out.println("You alrady have 1 Letter word Upgrade, would you like to Equip It?(y/n)");
				sel = input.nextLine();
				if(sel.equalsIgnoreCase("y")) {
					letterUpgrade = 4;
					System.out.println("Equipped!");
				}
				else if(sel.equalsIgnoreCase("n")) {
					System.out.println("Not Equipped!");
				}
			}
			while(!sel.equalsIgnoreCase("y") && !sel.equalsIgnoreCase("n"));
		}
		else if(sel.equalsIgnoreCase("7")) {
			do {
				System.out.println("Would you like to buy the 1 Letter word Upgrade for $3000.00?(y/n)");
				sel = input.nextLine();
				if(sel.equalsIgnoreCase("y")) {
					if(Bank.bank < 3000.00) {
						System.out.println("You cant aford this item.");
					}
					else {
						letterUpgrade = 4;
						fishingPole.boughtPoles += "1 Letter word Upgrade";
						Bank.subMoneys(3000.00);
						System.out.println("Equipped!");
					}
				}
				else if(sel.equalsIgnoreCase("n")) {
					System.out.println("Not Equipped!");
				}
			}
			while(!sel.equalsIgnoreCase("y") && !sel.equalsIgnoreCase("n"));
		}
		else if(sel.equalsIgnoreCase("8") && fishingPole.boughtPoles.contains("Fish bait: Worms")) {
			do {
				System.out.println("You alrady have Fish bait: Worms, would you like to Equip It?(y/n)");
				sel = input.nextLine();
				if(sel.equalsIgnoreCase("y")) {
					fishingPole.currentBaitName = "Fish bait: Worms";
					System.out.println("Equipped!");
				}
				else if(sel.equalsIgnoreCase("n")) {
					System.out.println("Not Equipped!");
				}
			}
			while(!sel.equalsIgnoreCase("y") && !sel.equalsIgnoreCase("n"));
		}
		else if(sel.equalsIgnoreCase("8")) {
			do {
				System.out.println("Would you like to buy the Fish bait: Worms for $150.00?(y/n)");
				sel = input.nextLine();
				if(sel.equalsIgnoreCase("y")) {
					if(Bank.bank < 150.00) {
						System.out.println("You cant aford this item.");
					}
					else {
						fishingPole.boughtPoles += "Fish bait: Worms";
						fishingPole.currentBaitName = "Fish bait: Worms";
						Bank.subMoneys(150.00);
						System.out.println("Equipped!");
					}
				}
				else if(sel.equalsIgnoreCase("n")) {
					System.out.println("Not Equipped!");
				}
			}
			while(!sel.equalsIgnoreCase("y") && !sel.equalsIgnoreCase("n"));
		}
		else if(sel.equalsIgnoreCase("9") && fishingPole.boughtPoles.contains("Fish bait: Chicken Nuggets")) {
			do {
				System.out.println("You alrady have Fish bait: Chicken Nuggets, would you like to Equip It?(y/n)");
				sel = input.nextLine();
				if(sel.equalsIgnoreCase("y")) {
					fishingPole.currentBaitName = "Fish bait: Chicken Nuggets";
					System.out.println("Equipped!");
				}
				else if(sel.equalsIgnoreCase("n")) {
					System.out.println("Not Equipped!");
				}
			}
			while(!sel.equalsIgnoreCase("y") && !sel.equalsIgnoreCase("n"));
		}
		else if(sel.equalsIgnoreCase("9")) {
			do {
				System.out.println("Would you like to buy the Fish bait: Chicken Nuggets for $500.00?(y/n)");
				sel = input.nextLine();
				if(sel.equalsIgnoreCase("y")) {
					if(Bank.bank < 500.00) {
						System.out.println("You cant aford this item.");
					}
					else {
						fishingPole.boughtPoles += "Fish bait: Chicken Nuggets";
						fishingPole.currentBaitName = "Fish bait: Chicken Nuggets";
						Bank.subMoneys(500.00);
						System.out.println("Equipped!");
					}
				}
				else if(sel.equalsIgnoreCase("n")) {
					System.out.println("Not Equipped!");
				}
			}
			while(!sel.equalsIgnoreCase("y") && !sel.equalsIgnoreCase("n"));
		}
		else if(sel.equalsIgnoreCase("10") && (fish.secret2 == true || fishingPole.name.equalsIgnoreCase("???"))) {
			do {
			    if(o == 0){
			        System.out.println("Would you like to buy ??? for $10,000.00?(y/n)");
			    }
				else if(o >= 1){
				    System.out.println("Would you like to buy ??? for $00,000.00?(y/n)");
				}
				sel = input.nextLine();
				if(sel.equalsIgnoreCase("y") && o == 0) {
					if(Bank.getMoneys() >= 10000.00){
					    System.out.println("PURCHASE COMPLETE.\nITEM NAME: ???\nWARNING: ITEM RECORD NOT FOUND.\nCOULD NOT EQUIP ITEM\nTRY EQUIPING THE ITEM AGAIN");
					    System.out.println("- $10,000.00");
					    Bank.subMoneys(10000.00);
					    o += 1;
					}
					else if(Bank.getMoneys() < 10000.00) {
					    System.out.println("STOP LYING!!!");
					    System.out.println("- $010101010101.01!!");
					    Bank.subMoneys(5000);
					}
				}
				else if(sel.equalsIgnoreCase("y") && o >= 1) {
				    System.out.println("PURCHASE COMPLETE.\nITEM NAME: ???\nWARNING: ITEM RECORD NOT FOUND.\nEQUIPPED\nThe rod feels cold in your hands.\nSomewhere beneath the water, something stirs.");
				    System.out.println("- $00,000.00");
					Bank.subMoneys(00000.00);
				    fishingPole.name = "???";
				    fishingPole.boughtPoles += "???";
					fishingPole.achSecretRod.changeCompletedMethod(true);
					fishingPole.achSecretRod.printThis();
				    if(poles.contains("???")){
				        poles.remove(poles.indexOf("???"));
				    }
				    o = 0;
				    fish.secret2 = false;
				}
				else if(sel.equalsIgnoreCase("n")) {
					System.out.println("Exiting");
					fish.Cfish = false;
				}
			}
			while(!sel.equalsIgnoreCase("y") && !sel.equalsIgnoreCase("n"));
		}
		if(fishingPole.achSecretRod.getCompleted() == false && fishingPole.boughtPoles.substring(11).contains("Rod")) {
			fishingPole.equipFirstRod.changeCompletedMethod(true);
			fishingPole.equipFirstRod.printThis();
		}
	}
	public static String buy(String num) {
		return "";
	}
	public static String getEquippedPole() {
		return fishingPole.getName();
	}
}