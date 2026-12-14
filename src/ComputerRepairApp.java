/*
 M Ellison
 ComputerRepairApp.Java
 Commenced: 25-10-26
*/

/* Software Development CA #1 */

// imports

import java.util.Scanner;

// code body

public class ComputerRepairApp{
	public static void main(String[] args){
		
		// declare variables
			// user inputs
		String customerName = "";
		String repairService = "";
		String menuChoice = "";
		String serviceChoice = "";
		String expressChoice = "";
		String studentChoice = "";
		
			// check for valid input
		String[] validMenuChoices = {"1", "2", "3"};
		String[] validServiceChoices = {"1", "2", "3", "4", "5"};
		boolean validChoice = false;
		
			// price list
		double serviceCharge = 0.0;
		double diagnosticCheckPrice = 30.0;
		double softwareInstallPrice = 45.0;
		double virusRemovalPrice = 60.0;
		double screenReplacementPrice = 120.0;
		
			// price options
		double expressCharge = 20.0;
		double studentDiscountActual = 0.0;
		
			// total
		double quotationTotal = 0.0;
		
			// persistent array
		double[] savedQuotations;
		savedQuotations = new double[5];
		int numberOfQuotations = 0;
		double quotationSum = 0.0;
		double quotationMean = 0.0;
		double highestQuotation = 0.0;
		double arrayLength = 0.0;
			
			// test for saved quotations in the array
		boolean quotations = false;
		
		// declare and create objects
			// instantiable class
		ComputerRepair charlieRomeo;
		charlieRomeo = new ComputerRepair();
		
			// imported scanner utility
		Scanner scan = new Scanner(System.in);
		
		// main menu
				// header
		System.out.println("");
		System.out.println("Matt's Cool Computer Repair Shop");
		System.out.println("--------------------------------");
		System.out.println("");
		
				// menu
		System.out.println("Welcome!\nPlease select an option from the menu below:\n(Type the number next to the option to make your selection)");
		System.out.println("");
		System.out.println("1. Create Quotation\n2. View Quotation Totals & Summary\n3. Exit");
		System.out.println("");
		
				// user input prompt
		while (!menuChoice.equals("3")){
			menuChoice = scan.nextLine();
			validChoice = false;
			
			for (int i = 0; i < validMenuChoices.length; i++){
				if (menuChoice.equals(validMenuChoices[i])){
					validChoice = true;
					break;
				}
			}
			
			if (!validChoice){
				System.out.println("\nInvalid selection. Please choose a numerical option from the menu.\n");
			}
			
				// quotation service
			else if (menuChoice.equals("1")){
				
				serviceChoice = "";
				System.out.println("");
				System.out.println("Service Options");
				System.out.println("---------------");
				System.out.println("");
				System.out.println("1. Diagonistic Check - €" + diagnosticCheckPrice + "\n2. Software Installation - €" + softwareInstallPrice + "\n3. Virus Removal - €" + virusRemovalPrice + "\n4. Screen Replacement - €" + screenReplacementPrice + "\n5. BACK\n");
				
				while (!serviceChoice.equals("5")){
					serviceChoice = scan.nextLine();
					validChoice = false;
					
					for (int i = 0; i < validServiceChoices.length; i++){
						if (serviceChoice.equals(validServiceChoices[i])){
							validChoice = true;
							break;
						}
					}
					
					if (!validChoice){
						System.out.println("\nInvalid selection. Please choose a numerical option from the menu.\n");
					}
					else if (serviceChoice.equals("5")){
						// return to top menu
						menuChoice = "";
						System.out.println("");
						System.out.println("Matt's Cool Computer Repair Shop");
						System.out.println("--------------------------------");
						System.out.println("");
						
						System.out.println("Welcome!\nPlease select an option from the menu below:\n(Type the number next to the option to make your selection)");
						System.out.println("");
						System.out.println("1. Create Quotation\n2. View Quotation Totals & Summary\n3. Exit");
						System.out.println("");
					}
					else{
						// validate & record customer name
						customerName = "";
						
						System.out.println("");
						System.out.println("Please enter customer name.");
						
						while (customerName.length() < 3 || customerName.charAt(0) == ' '){
							customerName = scan.nextLine();
							
							if (customerName.length() >= 3 && customerName.charAt(0) != ' '){
								charlieRomeo.setCustomerName(customerName);
							}
							else{
								System.out.println("");
								System.out.println("Invalid. Please enter a valid customer name.");
							}
						}
						
						// record service & price
						charlieRomeo.setServiceChoice(serviceChoice);
						charlieRomeo.computeQuotation();
						
							// save serviceCharge before adding extras
						quotationTotal = charlieRomeo.getQuotation();
						serviceCharge = quotationTotal;
						
						if (serviceChoice.equals("1")){
							repairService = "Diagnostic Check";
						}
						else if (serviceChoice.equals("2")){
							repairService = "Software Installation";
						}
						else if (serviceChoice.equals("3")){
							repairService = "Virus Removal";
						}
						else{
							repairService = "Screen Replacement";
						}
						
						// apply express charge
						System.out.println("");
						System.out.println("Does the customer want Express Service? [Y/N]");
						expressChoice = "";
						
						while (!expressChoice.equals("y") && !expressChoice.equals("n")){
							expressChoice = scan.nextLine().toLowerCase();
							
							if (expressChoice.equals("y")){
								charlieRomeo.setExpressChoice(expressChoice);
								charlieRomeo.computeExpressCharge();
								expressCharge = 20;
							}
							else if (!expressChoice.equals("y") && !expressChoice.equals("n")){
								System.out.println("");
								System.out.println("Invalid choice. Please select 'Y' or 'N'.");
								System.out.println("");
							}
							else{
								expressCharge = 0.0;
							}
						}

						// apply student discount
						System.out.println("");
						System.out.println("Is the customer a student? (Check for valid Student ID) [Y/N]");
						studentChoice = "";
						
						while (!studentChoice.equals("y") && !studentChoice.equals("n")){
							studentChoice = scan.nextLine().toLowerCase();
							
							if (studentChoice.equals("y")){
								charlieRomeo.setStudentChoice(studentChoice);
								charlieRomeo.computeStudentDiscount();
								studentDiscountActual = charlieRomeo.getStudentDiscount();
							}
							else if (!studentChoice.equals("y") && !studentChoice.equals("n")){
								System.out.println("");
								System.out.println("Invalid choice. Please select 'Y' or 'N'.");
								System.out.println("");
							}
							else{
								studentDiscountActual = 0.0;
							}
						}
						
						// set storage array
						quotationTotal = charlieRomeo.getQuotation();
						boolean successfullySaved = false;
						
						for (int i = 0; i < savedQuotations.length; i++){
							if (savedQuotations[i] == 0.0){
								savedQuotations[i] = quotationTotal;
								successfullySaved = true;
								break;
							}
						}
						
						// print quotation
						if (successfullySaved == true){
							System.out.println("");
							System.out.println("QUOTATION SUMMARY");
							System.out.println("-----------------");
							System.out.println("");
							
							System.out.println("Customer: " + customerName + "\nRepair Service: " + repairService + "\nBase Price: €" + serviceCharge + "\nStudent Discount: €" + studentDiscountActual + "\nExpress Charge: €" + expressCharge + "\n\nTOTAL: €" + quotationTotal);
							
							charlieRomeo.setSavedQuotations(savedQuotations);
							quotations = true;
						}
						else{
							System.out.println("\nERROR. Quotation Storage is full. No more Quotations can be processed at this time.");
						}
						
						// return to top menu
						menuChoice = "";
						System.out.println("\n\n");
						System.out.println("Matt's Cool Computer Repair Shop");
						System.out.println("--------------------------------");
						System.out.println("");
						
						System.out.println("Would You Like To Select Additional Services?\n(Type the number next to the option to make your selection)");
						System.out.println("");
						System.out.println("1. Create Quotation\n2. View Quotation Totals & Summary\n3. Exit");
						System.out.println("");
						
						break;
					}
				}
			}
			
				// view summary
			else if (menuChoice.equals("2")){
				
					// compute methods from instantiable class
				charlieRomeo.computeQuotationSum();
				charlieRomeo.computeQuotationMean();
				charlieRomeo.selectHighestQuotation();
					
					// get methods from instantiable class
				quotationSum = charlieRomeo.getQuotationSum();
				arrayLength = charlieRomeo.getArrayLength();
				quotationMean = charlieRomeo.getQuotationMean();
				highestQuotation = charlieRomeo.getHighestQuotation();
				
					// print output
				System.out.println("");
				System.out.println("Quotations Summary Report");
				System.out.println("------------------");
				System.out.println("");
				
				if (quotations == true){
					System.out.println("");
					System.out.println("No. of Quotations: " + arrayLength);
					
					for (int i = 0; i < savedQuotations.length; i++){
						if (savedQuotations[i] != 0.0){
							System.out.println("Quotation " + (i + 1) + ".     €" + savedQuotations[i]);
						}
					}
					
					System.out.println("TOTAL VALUE: €" + quotationSum);
					System.out.println("-----------");
					System.out.println("");
					System.out.println("Highest Quote: €" + highestQuotation);
					System.out.println("Mean Value: €" + quotationMean);
				}
				else{
					System.out.println("");
					System.out.println("No quotation summary report to display at this time.");
					System.out.println("");
				}
				
			// return to top menu
			menuChoice = "";
			System.out.println("\n\n");
			System.out.println("Matt's Cool Computer Repair Shop");
			System.out.println("--------------------------------");
			System.out.println("");
			
			System.out.println("Would You Like To Select Additional Services?\n(Type the number next to the option to make your selection)");
			System.out.println("");
			System.out.println("1. Create Quotation\n2. View Quotation Totals & Summary\n3. Exit");
			System.out.println("");
			}
			
			else{
				System.out.println("");
				System.out.println("Program terminating. Thank you.");
				System.out.println("");
			}
		}		
	}
}
