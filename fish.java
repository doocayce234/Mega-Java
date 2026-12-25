import java.util.*;
import  java.io.*;
public class fish {
	public static boolean secret = false;
	public static boolean secret2 = false;
	public static boolean Cfish = false;
	public static volatile String userInput = null;
	public static Scanner input;
	public static boolean tryThis = true;
	public static int n = 0;
	public static Queue<String> forcedInputs = new LinkedList<>();
	public static void main(String[] args) throws InterruptedException {
		fishingPole.setAchievementObjects();
		input = new Scanner(System.in);
		boolean loop = true;//hello :) (this was typed from me phone)
		do {
			System.out.println("Welcome to the FISH game!");
			System.out.println("select an option\n1. Play\n2. Rules\n3. Save\n4. Load\n5. Exit");
			String sel = "";
			boolean fishCaught = true;
			try {
				sel = getInput(input);
			}
			catch(Exception e) {
				System.out.println("The first one!");
			}
			if(sel.equalsIgnoreCase("1")) {
				boolean keepInLoop = true;
				do {
					keepInLoop = true;
					if(n == 2 || n == 0) {
						if(secret == true) {
							System.out.println("1. Fish\n2. Fish Continuesly\n3. Shop\n4. See your Bank balence\n5. See your caught fish's\n6. Get a Fish's price\n7. Check your stats\n8. Achievements\n9. ???\n10. Retun to main menu");
						}
						else {
							System.out.println("1. Fish\n2. Fish Continuesly\n3. Shop\n4. See your Bank balence\n5. See your caught fish's\n6. Get a Fish's price\n7. Check your stats\n8. Achievements\n9. Retun to main menu");
						}
					}
					try {
						sel = getInput(input);
						if(n >= 2) {
							n = 0;
						}
						if(fishCaught == false && n == 1) {
							n = n + 1;
						}
					}
					catch(Exception e) {
						System.out.println("The second one!");
					}
					if(sel.equalsIgnoreCase("1")) {
						if(fishingPole.name.equalsIgnoreCase("???")) {
							if(Math.random() > .500) {
								System.out.print("LINE CAST...\n");
							}
							else {
								System.out.println("SIGNAL LOST...");
							}
						}
						else if(fishingPole.name.equalsIgnoreCase("???")) {
							System.out.print("You cast your line\n");
						}
						fishCaught = catchFish(input, false);
						if(fishCaught == true) {
							String ranFish = fishlist.getRan();
							double ranFishPrice = 0.0;
							for(int i = 0; i < ranFish.length(); i = i + 1) {
								if(ranFish.substring(i, i + 1).matches("[0-9]")) {
									ranFishPrice = Double.parseDouble(ranFish.substring(i));
									ranFish = ranFish.substring(0, i);
									ranFishPrice = fishingPole.applyBonus(ranFish, ranFishPrice);
									i = ranFish.length() + 1;
								}
							}
							if(fishingPole.name.equalsIgnoreCase("???") && ranFish.contains("Rare") && Math.random() > .500) {
								System.out.println("You caught something the records say does not exist.\nIt appers to be worth " + ranFishPrice);
							}
							else if(fishingPole.name.equalsIgnoreCase("???") && ranFish.contains("Rare")) {
								System.out.println("You caught a " + ranFish + " thats worth " + ranFishPrice + "\nA shadow moves beneath the surface.");
							}
							else if(ranFish.contains("Gliched")) {
								System.out.println("ERROR: UNKNOWN SPECIES.\nVALUE: ????\nThe fish is still moving.");
							}
							else {
								System.out.println("You caught a " + ranFish + " thats worth " + ranFishPrice);
							}
							if(ranFish.contains("Rare")) {
								System.out.println("entered the rare achievement if statement");
								fishingPole.rareCatchCounter ++;
								if(fishingPole.rareCatchCounter == 1) {
									fishingPole.rareCatchCounterAchievement.changeMethod("Is This Rare?...", "Catch your first Rare fish", true);
									fishingPole.rareCatchCounterAchievement.printThis();
									Achievements firstRareAchievement = new Achievements("Is This Rare?...", "Catch your first Rare fish", true);
									fishingPole.setAchievementObjects();
									System.out.println("+ $50");
									Bank.addMoneys(50);
								}
								else if(fishingPole.rareCatchCounter == 25) {
									fishingPole.rareCatchCounterAchievement.changeMethod("Wow...Thats Rare", "Catch 25 Rare fish", true);
									fishingPole.rareCatchCounterAchievement.printThis();
									Achievements secondRareAchievement = new Achievements("Wow...Thats Rare", "Catch 25 Rare fish", true);
									fishingPole.setAchievementObjects();
									System.out.println("+ $80");
									Bank.addMoneys(80);
								}
								else if(fishingPole.rareCatchCounter == 100) {
									fishingPole.rareCatchCounterAchievement.changeMethod("DANG!!! BOY!", "Catch 100 Rare fish", true);
									fishingPole.rareCatchCounterAchievement.printThis();
									Achievements thirdRareAchievement = new Achievements("DANG!!! BOY!", "Catch 100 Rare fish", true);
									fishingPole.setAchievementObjects();
									System.out.println("+ $400");
									Bank.addMoneys(400);
								}
							}
							if(ranFish.contains("Gliched")) {
								fishingPole.glichedCatchCounter ++;
								if(fishingPole.glichedCatchCounter == 1) {
									fishingPole.glichedCatchCounterAchievement.changeMethod("What The Heck Is This!? creepy...", "Catch your first Gliched fish", true);
									fishingPole.glichedCatchCounterAchievement.printThis();
									Achievements firstGlichedAchievement = new Achievements("What The Heck Is This!? creepy...", "Catch your first Gliched fish", true);
									fishingPole.setAchievementObjects();
									System.out.println("+ $500");
									Bank.addMoneys(500);
								}
								else if(fishingPole.glichedCatchCounter == 25) {
									fishingPole.glichedCatchCounterAchievement.changeMethod("Okay. how did these fish get like this?", "Catch 25 Gliched fish", true);
									fishingPole.glichedCatchCounterAchievement.printThis();
									Achievements secondGlichedAchievement = new Achievements("Okay. how did these fish get like this?", "Catch 25 Gliched fish", true);
									fishingPole.setAchievementObjects();
									System.out.println("+ $800");
									Bank.addMoneys(800);
								}
								else if(fishingPole.glichedCatchCounter == 100) {
									fishingPole.glichedCatchCounterAchievement.changeMethod("what, is, life......", "Catch 100 Gliched fish", true);
									fishingPole.glichedCatchCounterAchievement.printThis();
									Achievements thirdGlichedAchievement = new Achievements("what, is, life......", "Catch 100 Gliched fish", true);
									fishingPole.setAchievementObjects();
									System.out.println("+ $4000");
									Bank.addMoneys(4000);
								}
							}
							if(fishingPole.name.equalsIgnoreCase("???") && Math.random() < .100) {
								System.out.print("...you have been here before.\n");
							}
							else if(fishingPole.name.equalsIgnoreCase("???") && Math.random() < .100) {
								System.out.println("DON'T LOOK UNDER THE WATER.\n");
							}
							else if(fishingPole.name.equalsIgnoreCase("???") && Math.random() < .100) {
								System.out.println("The rod whispers your name.\n");
							}
							System.out.println();
							if(fishingPole.catchCounter == 1) {
								fishingPole.achFirstFish.changeCompletedMethod(true);
								fishingPole.achFirstFish.printThis();
								System.out.println("+ $12.34");
								Bank.addMoneys(12.34);
							}
						}
					}
					else if(sel.equalsIgnoreCase("2")) {
						Cfish = false;
						do {
							System.out.println("Would you like to continuesly fish util you type 'exit'? (y/n)");
							sel = input.nextLine();
							if(sel.equalsIgnoreCase("y")) {
								Cfish = true;
							}
							else if(sel.equalsIgnoreCase("n")) {
								System.out.println("Exiting");
								Cfish = false;
							}
						}
						while(sel.equalsIgnoreCase("y") && sel.equalsIgnoreCase("n"));
						while(Cfish == true) {
							if(fishingPole.name.equalsIgnoreCase("???")) {
								if(Math.random() > .500) {
									System.out.print("LINE CAST...\nType exit to 'exit'\n");
								}
								else {
									System.out.print("SIGNAL LOST...\nType exit to 'exit'\n");
								}
							}
							fishCaught = catchFish(input, true);
							if(fishCaught == true) {
								String ranFish = fishlist.getRan();
								double ranFishPrice = 0.0;
								for(int i = 0; i < ranFish.length(); i = i + 1) {
									if(ranFish.substring(i, i + 1).matches("[0-9]")) {
										ranFishPrice = Double.parseDouble(ranFish.substring(i));
										ranFish = ranFish.substring(0, i);
										ranFishPrice = fishingPole.applyBonus(ranFish, ranFishPrice);
										i = ranFish.length() + 1;
									}
								}
								if(fishingPole.name.equalsIgnoreCase("???") && ranFish.contains("Rare") && Math.random() > .500) {
									if(fishlist.caughtFishNames.contains("Rare")) {

									}
									System.out.println("You caught something the records say does not exist.\nIt appers to be worth " + ranFishPrice);
								}
								else if(fishingPole.name.equalsIgnoreCase("???") && ranFish.contains("Rare")) {
									System.out.println("You caught a " + ranFish + " thats worth " + ranFishPrice + "\nA shadow moves beneath the surface.");
								}
								else if(ranFish.contains("Gliched")) {
									System.out.println("ERROR: UNKNOWN SPECIES.\nVALUE: ????\nThe fish is still moving.");
								}
								else {
									System.out.println("You caught a " + ranFish + " thats worth " + ranFishPrice);
								}
								if(fishingPole.name.equalsIgnoreCase("???") && Math.random() < .100) {
									System.out.print("...you have been here before.\n");
								}
								else if(fishingPole.name.equalsIgnoreCase("???") && Math.random() < .100) {
									System.out.println("DON'T LOOK UNDER THE WATER.\n");
								}
								else if(fishingPole.name.equalsIgnoreCase("???") && Math.random() < .100) {
									System.out.println("The rod whispers your name.\n");
								}
								if(ranFish.contains("Rare")) {
									System.out.println("entered the rare achievement if statement");
									fishingPole.rareCatchCounter ++;
									if(fishingPole.rareCatchCounter == 1) {
										fishingPole.rareCatchCounterAchievement.changeMethod("Is This Rare?...", "Catch your first Rare fish", true);
										fishingPole.rareCatchCounterAchievement.printThis();
										Achievements firstRareAchievement = new Achievements("Is This Rare?...", "Catch your first Rare fish", true);
										fishingPole.setAchievementObjects();
										System.out.println("+ $50");
										Bank.addMoneys(50);
									}
									else if(fishingPole.rareCatchCounter == 25) {
										fishingPole.rareCatchCounterAchievement.changeMethod("Wow...Thats Rare", "Catch 25 Rare fish", true);
										fishingPole.rareCatchCounterAchievement.printThis();
										Achievements secondRareAchievement = new Achievements("Wow...Thats Rare", "Catch 25 Rare fish", true);
										fishingPole.setAchievementObjects();
										System.out.println("+ $80");
										Bank.addMoneys(80);
									}
									else if(fishingPole.rareCatchCounter == 100) {
										fishingPole.rareCatchCounterAchievement.changeMethod("DANG!!! BOY!", "Catch 100 Rare fish", true);
										fishingPole.rareCatchCounterAchievement.printThis();
										Achievements thirdRareAchievement = new Achievements("DANG!!! BOY!", "Catch 100 Rare fish", true);
										fishingPole.setAchievementObjects();
										System.out.println("+ $400");
										Bank.addMoneys(400);
									}
								}
								if(ranFish.contains("Gliched")) {
									fishingPole.glichedCatchCounter ++;
									if(fishingPole.glichedCatchCounter == 1) {
										fishingPole.glichedCatchCounterAchievement.changeMethod("What The Heck Is This!? creepy...", "Catch your first Gliched fish", true);
										fishingPole.glichedCatchCounterAchievement.printThis();
										Achievements firstGlichedAchievement = new Achievements("What The Heck Is This!? creepy...", "Catch your first Gliched fish", true);
										fishingPole.setAchievementObjects();
										System.out.println("+ $500");
										Bank.addMoneys(500);
									}
									else if(fishingPole.glichedCatchCounter == 25) {
										fishingPole.glichedCatchCounterAchievement.changeMethod("Okay. how did these fish get like this?", "Catch 25 Gliched fish", true);
										fishingPole.glichedCatchCounterAchievement.printThis();
										Achievements secondGlichedAchievement = new Achievements("Okay. how did these fish get like this?", "Catch 25 Gliched fish", true);
										fishingPole.setAchievementObjects();
										System.out.println("+ $800");
										Bank.addMoneys(800);
									}
									else if(fishingPole.glichedCatchCounter == 100) {
										fishingPole.glichedCatchCounterAchievement.changeMethod("what, is, life......", "Catch 100 Gliched fish", true);
										fishingPole.glichedCatchCounterAchievement.printThis();
										Achievements thirdGlichedAchievement = new Achievements("what, is, life......", "Catch 100 Gliched fish", true);
										fishingPole.setAchievementObjects();
										System.out.println("+ $4000");
										Bank.addMoneys(4000);
									}
								}
								System.out.println();
								if(fishingPole.catchCounter == 1) {
									fishingPole.achFirstFish.changeCompletedMethod(true);
									fishingPole.achFirstFish.printThis();
									System.out.println("+ $12.34");
									Bank.addMoneys(12.34);
								}
							}
						}
					}
					else if(sel.equalsIgnoreCase("3")) {
						shop.printShop();
						if(fishingPole.boughtPoles.length() > 12 && fishingPole.boughtFirstItem.getCompleted() == false) {
							fishingPole.boughtFirstItem.changeCompletedMethod(true);
							fishingPole.boughtFirstItem.printThis();
							System.out.println("+ $20.00");
							Bank.addMoneys(20.00);
						}
					}
					else if(sel.equalsIgnoreCase("4")) {
						System.out.println("Your Bank balence is $" + Bank.getMoneys());
					}
					else if(sel.equalsIgnoreCase("5")) {
						System.out.println(fishlist.getcaughtFishName());
					}
					else if(sel.equalsIgnoreCase("6")) {
						String fishName = "";
						String[] split = null;
						do {
							System.out.println("Enter a fish's name or type exit");
							try {
								fishName = getInput(input);
								split = fishName.split(" ");
								if(fishName.contains(" Tuna") || fishName.contains(" Carp") || fishName.contains(" Perch") || fishName.contains(" Char")){
								    fishName = (split[split.length - 2].substring(0, 1).toUpperCase() + split[split.length - 2].substring(1).toLowerCase() + " " + split[split.length - 1].substring(0, 1).toUpperCase() + split[split.length - 1].substring(1).toLowerCase()).replaceAll("[^a-zA-Z0-9]+", "");
								}
								else{
								    fishName = (split[split.length - 1].substring(0, 1).toUpperCase() + split[split.length - 1].substring(1).toLowerCase().replaceAll("[^a-zA-Z0-9]+", ""));
								}
							}
							catch(Exception e) {}
							if(fishlist.fish.contains(fishName)) {
								System.out.println(fishlist.getFishPrice(fishName));
							}
							else if(fishName.equalsIgnoreCase("exit")) {
								System.out.println("Exiting");
							}
							else {
								System.out.println("No such Fish!!!");
							}
						}
						while(!fishName.equalsIgnoreCase("exit"));

					}
					else if(sel.equalsIgnoreCase("7")) {
						System.out.println("Bank: " + Bank.getMoneys() + "\nTotal earnd money: " + Bank.permanateBank + "\nMoney Spent: " + Bank.moneySpent + "\nEquiped Fishing Pole: " + fishingPole.name + "\nCatch Counter: " + fishingPole.catchCounter + "\nRare catch counter: " + fishingPole.rareCatchCounter + "\nGliched catch counter: " + fishingPole.glichedCatchCounter + "\nMystic Bonus: " + fishingPole.mysticBonus + "\nLegend Boost: " + fishingPole.permanentBoost + "\nLetter Upgrade Boost: " + (5 - shop.letterUpgrade) + " Letters" + "\nEquipped Bait: " + (fishingPole.currentBaitName.equalsIgnoreCase("") ? "None Equipped" : fishingPole.currentBaitName) + "\n??????: " + secret);
						for(int i = 0; i < shop.poles.size(); i = i + 1) {
							if(fishingPole.boughtPoles.contains(shop.poles.get(i))) {
								System.out.println(shop.poles.get(i) + ": Bought");
							}
							else {
								System.out.println(shop.poles.get(i) + ": Not Bought");
							}
						}
						System.out.println(fishlist.getCaughtFishList());
					}
					else if(sel.equalsIgnoreCase("8")) {
						System.out.println("Printing Achievements!");
						for(int i = 0; i < Achievements.achievementsList.size(); i = i + 1) {
							if(i != 3 && i != 2) {
								System.out.println("\n" + (i + 1) + ". " + Achievements.printAchievement(i));
							}
						}
					}
					else if((sel.equalsIgnoreCase("9") && secret == false) || (sel.equalsIgnoreCase("10") && secret == true)) {
						keepInLoop = false;
					}
					else if(sel.equalsIgnoreCase("9") && secret == true) {
						do {
							System.out.println("Do you have $10,000.00? (y/n)");
							sel = input.nextLine();
							if(sel.equalsIgnoreCase("y")) {
								if(Bank.getMoneys() < 10000.00) {
									System.out.println("YOU DONT HAVE $10,000.00!!!!!!");
									System.out.println("- $10,000.00!!! FOR LYING!!!");
									Bank.subMoneys(Bank.getMoneys());
								}
								else if(Bank.getMoneys() >= 10000.00) {
									System.out.println("g00d");
									try {
										Thread.sleep(100);
										System.out.print(".");
										Thread.sleep(100);
										System.out.print(".");
										Thread.sleep(100);
										System.out.print(".");
										Thread.sleep(500);
									}
									catch(Exception e) {}
									System.out.println("C!eck TThne $t0re");
									if(0 == 0) {
										shop.poles.add("???");
									}
								}
								secret = false;
								secret2 = true;
							}
							else if(sel.equalsIgnoreCase("n")) {
								System.out.println("N̷O̷ ̷M̷O̷N̷E̷Y̷.̷.̷.̷ ̷N̷O̷ ̷E̷S̷C̷A̷P̷E̷.̷");
								System.out.println("T̷h̷a̷n̷k̷’̷s̷ ̷f̷o̷r̷ ̷b̷e̷i̷n̷g̷ ̷h̷o̷n̷e̷s̷t̷");
							}
						}
						while(!sel.equalsIgnoreCase("y") && !sel.equalsIgnoreCase("n"));
					}
				}
				while(keepInLoop);
			}
			else if(sel.equalsIgnoreCase("2")) {
				System.out.println("you dont need no rules!");
			}
			else if(sel.equalsIgnoreCase("3")) {
				System.out.println("are you sure you want to save?(y/n)");
				try {
					sel = getInput(input);
				}
				catch(Exception e) {}
				if(sel.equalsIgnoreCase("y")) {
					System.out.println("Saving...");
					try(FileWriter writer = new FileWriter("save.txt")) {
						writer.write("Bank: " + Bank.bank + "\npermanateBank: " + Bank.permanateBank + "\nmoneySpent: " + Bank.moneySpent + "\nname: " + fishingPole.name + "\nboughtPoles: " + fishingPole.boughtPoles + "\ncatchCounter: " + fishingPole.catchCounter + "\nrareCatchCounter: " + fishingPole.rareCatchCounter + "\nglichedCatchCounter: " + fishingPole.glichedCatchCounter + "\nmysticBouns: " + fishingPole.mysticBonus + "\npermanentBoost: " + fishingPole.permanentBoost + "\nletterUpgrade: " + shop.letterUpgrade + "\nEquipped bait: " + fishingPole.currentBaitName + "\nsecret: " + secret);
						for(int i = 0; i < fishlist.caughtFishNames.size(); i = i + 1) {
							if(i == 0) {
								writer.write("\n" + fishlist.caughtFishNames.get(i));
							}
							else {
								writer.write(", " + fishlist.caughtFishNames.get(i));
							}
						}
						writer.flush();
						System.out.println("Saved!");
						File f = new File("save.txt");
						System.out.println("Exists: " + f.exists());
						System.out.println("Path: " + f.getAbsolutePath());
						System.out.println("Size: " + f.length());
					}
					catch(Exception ex) {
						System.out.println("Error, no file");
					}
				}
			}
			else if(sel.equalsIgnoreCase("4")) {
				System.out.print("are you sure you want to Load? This will delete you current data.(y/n)");
				try {
					sel = getInput(input);
				}
				catch(Exception e) {}
				if(sel.equalsIgnoreCase("y")) {
					File file;
					try {
						file = new File("save.txt");
						Scanner reader = new Scanner(file);
						Bank.bank = Double.parseDouble(reader.nextLine().substring(6));
						Bank.permanateBank = Double.parseDouble(reader.nextLine().substring(15));
						if(Bank.permanateBank > 999.99) {
							fishingPole.achRich.changeCompletedMethod(true);
						}
						Bank.moneySpent = Double.parseDouble(reader.nextLine().substring(12));
						if(Bank.moneySpent > 0.00) {
							fishingPole.boughtFirstItem.changeCompletedMethod(true);
						}
						fishingPole.name = reader.nextLine().substring(6);
						fishingPole.boughtPoles = reader.nextLine().substring(13);
						if(fishingPole.boughtPoles.length() > "Beginner Rod".length()) {
							fishingPole.equipFirstRod.changeCompletedMethod(true);
						}
						if(fishingPole.boughtPoles.contains("???")) {
							fishingPole.achSecretRod.changeCompletedMethod(true);
						}
						fishingPole.catchCounter = Integer.parseInt(reader.nextLine().substring(14));
						if(fishingPole.catchCounter > 0) {
							fishingPole.achFirstFish.changeCompletedMethod(true);
						}
						fishingPole.rareCatchCounter = Integer.parseInt(reader.nextLine().substring(18));
						if(fishingPole.rareCatchCounter > 0) {
							if(fishingPole.rareCatchCounter > 1) {
								if(fishingPole.rareCatchCounter > 25) {
									if(fishingPole.rareCatchCounter >= 100) {
										Achievements thirdRareAchievement = new Achievements("DANG!!! BOY!", "Catch 100 Rare fish", true);
										fishingPole.setAchievementObjects();
									}
								}
								else if(fishingPole.rareCatchCounter >= 25) {
									Achievements secondRareAchievement = new Achievements("Wow...Thats Rare", "Catch 25 Rare fish", true);
									fishingPole.setAchievementObjects();
								}
							}
							else if(fishingPole.rareCatchCounter >= 1) {
								Achievements firstRareAchievement = new Achievements("Is This Rare?...", "Catch your first Rare fish", true);
								fishingPole.setAchievementObjects();
							}
						}
						fishingPole.glichedCatchCounter = Integer.parseInt(reader.nextLine().substring(21));
						if(fishingPole.glichedCatchCounter > 0) {
							if(fishingPole.glichedCatchCounter > 1) {
								if(fishingPole.glichedCatchCounter > 25) {
									if(fishingPole.glichedCatchCounter >= 100) {
										Achievements thirdGlichedAchievement = new Achievements("what, is, life......", "Catch 100 Gliched fish", true);
										fishingPole.setAchievementObjects();
									}
								}
								else if(fishingPole.glichedCatchCounter >= 25) {
									Achievements secondGlichedAchievement = new Achievements("Okay. how did these fish get like this?", "Catch 25 Gliched fish", true);
									fishingPole.setAchievementObjects();
								}
							}
							else if(fishingPole.glichedCatchCounter >= 1) {
								Achievements firstGlichedAchievement = new Achievements("What The Heck Is This!? creepy...", "Catch your first Gliched fish", true);
								fishingPole.setAchievementObjects();
							}
						}
						fishingPole.mysticBonus = Double.parseDouble(reader.nextLine().substring(13));
						fishingPole.permanentBoost = Double.parseDouble(reader.nextLine().substring(16));
						shop.letterUpgrade = Integer.parseInt(reader.nextLine().substring(15));
						fishingPole.currentBaitName = reader.nextLine().substring(15);
						secret = Boolean.parseBoolean(reader.nextLine().substring(8));
						String[] temp = reader.nextLine().split(", ");
						Collections.addAll(fishlist.caughtFishNames, temp);
					}
					catch(Exception ex) {
						System.out.println("Error: " + ex);
					}
				}
			}
			else if(sel.equalsIgnoreCase("5")) {
				System.out.println("You caught " + fishingPole.catchCounter + " Fish\nAnd made " + Bank.permanateBank + "\nAnd spent " + Bank.moneySpent + "\nYour final Bank balance is " + Bank.bank);
				loop = false;
			}
		}
		while(loop);
	}
	public static void secret() {
		if(fishingPole.boughtPoles.contains("Traveler Rod") && fishingPole.boughtPoles.contains("Fortune Rod") && fishingPole.boughtPoles.contains("Mystic Rod") && fishingPole.boughtPoles.contains("Legend Rod")) {
			System.out.println("Your bought all the poles, YOU secret!");
			System.out.println("Here is a bonus!");
			System.out.println("+ $1,000.00 moneys!!!");
			secret = true;
			Bank.addMoneys(1000.00);
		}
	}
	public static boolean catchFish(Scanner in, boolean CfishOrNot) throws InterruptedException {
		userInput = null;
		String abc = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

		for (int i = 0; i < 21 + shop.letterUpgrade; i++) {
			int k = (int) (Math.random() * abc.length());
			abc = abc.substring(0, k) + abc.substring(k + 1);
		}
		if((Math.random() < .050) && shop.letterUpgrade == 4) {
			abc = "HAHAHA-ABCDEFGHIJKLMNOPQRSTUVWXYZ-HAHAHA";
		}
		else if((Math.random() < .050) && shop.letterUpgrade == 0) {
			abc = "URGAY";
		}
		else if((Math.random() < .050) && shop.letterUpgrade == 2) {
			abc = "TIT";
		}
		System.out.println("You have 5 Seconds type '" + abc + "'");
		Thread thread = new Thread(() -> {
			try {
				boolean isBlank = false;
				StringBuilder sb = new StringBuilder();
				long start = System.currentTimeMillis();

				while (System.currentTimeMillis() - start < 5000) {
					if (System.in.available() > 0) {
						int c = System.in.read();
						if (c == '\n' || c == '\r') {
							userInput = sb.toString().toUpperCase();
							if(userInput.equalsIgnoreCase("") || userInput.equalsIgnoreCase("\n")) {
								isBlank = true;
							}
							break;
						}
						sb.append((char)c);
					}
				}
				if(isBlank == true) {
					userInput = "thisIsBlank";
				}
			} catch (Exception e) {
				System.out.println("Error within Thread");
			}
		});

		thread.start();
		thread.join(5000);
		if(abc.equalsIgnoreCase("HAHAHA-ABCDEFGHIJKLMNOPQRSTUVWXYZ-HAHAHA")) {
			System.out.println("\nWow, impressive!");
			return true;
		}
		if(userInput != null && userInput.equalsIgnoreCase("thisIsBlank")) {
			System.out.println("Blank...ok");
			return false;
		}
		if (userInput == null || userInput.isEmpty()) {
			System.out.println("\nYou ran out of time!");
			n = n + 1;
			System.out.println("Press Enter to continue...");
			input.nextLine();
			forcedInputs.add("");
			return false;
		}
		if (userInput.equals(abc)) {
			System.out.println("\nGood Job!!!");
			return true;
		}
		else if(CfishOrNot == true && userInput.equalsIgnoreCase("exit")) {
			Cfish = false;
			return false;
		}
		else if(!userInput.equals(abc)) {
			System.out.println("'" + userInput + "' does not equal " + abc + " you goof!");
			return false;
		}
		forcedInputs.add("");
		return false;
	}


	public static String getInput(Scanner input) {
		if (!forcedInputs.isEmpty()) {
			return forcedInputs.poll();
		}
		return input.nextLine();
	}
}
