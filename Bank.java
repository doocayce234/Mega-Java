public class Bank {
	public static double bank = 0.0;
	public static double permanateBank = 0.0;
	public static double moneySpent = 0.0;
	public static double getMoneys() {
		return bank;
	}
	public static void addMoneys(double moneysToAdd) {
		bank += moneysToAdd;
		permanateBank += moneysToAdd;
	}
	public static void subMoneys(double moneysToSub) {
		bank -= moneysToSub;
		moneySpent += moneysToSub;
	}
}