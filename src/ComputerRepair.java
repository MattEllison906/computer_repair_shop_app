/*
 M Ellison
 ComputerRepair.Java
 Commenced: 25-10-26
*/

/* Software Development CA #1 */

public class ComputerRepair{

	// declare variables
		// user input
	private String customerName;
	private String menuChoice;
	private String serviceChoice;
	private String expressChoice;
	private String studentChoice;
	
		// price options
	private double expressCharge;
	private double studentDiscount;
	private double studentDiscountActual;
	
		// price list
	private double diagnosticCheckPrice;
	private double softwareInstallPrice;
	private double virusRemovalPrice;
	private double screenReplacementPrice;
	
		// total
	private double quotationTotal;
	
		// persistent array
	private double[] savedQuotations;
	private double quotationSum;
	private double quotationMean;
	private double highestQuotation;
	private int arrayLength;
	
	// constructor
	public ComputerRepair(){
		customerName = "";
		menuChoice = "";
		expressCharge = 20.0;
		studentDiscount = 0.9;
		diagnosticCheckPrice = 30.0;
		softwareInstallPrice = 45.0;
		virusRemovalPrice = 60.0;
		screenReplacementPrice = 120.0;
		quotationTotal = 0.0;
		savedQuotations = new double[5];
		quotationSum = 0.0;
		quotationMean = 0.0;
		highestQuotation = 0.0;
		arrayLength = 0;
	}
	
	// set methods
		// user input
	public void setCustomerName(String customerName){
		this.customerName = customerName;
	}
	
	public void setMenuChoice(String menuChoice){
		this.menuChoice = menuChoice;
	}
	
	public void setServiceChoice(String serviceChoice){
		this.serviceChoice = serviceChoice;
	}
	
	public void setExpressChoice(String expressChoice){
		this.expressChoice = expressChoice;
	}
	
	public void setStudentChoice(String studentChoice){
		this.studentChoice = studentChoice;
	}
	
		// quotation storage array
	public void setSavedQuotations(double[] savedQuotations){
		this.savedQuotations = savedQuotations;
	}
	
	public void setQuotationSum(double quotationSum){
		this.quotationSum = quotationSum;
	}
	
	public void setQuotationMean(double quotationMean){
		this.quotationMean = quotationMean;
	}
	
	public void setHighestQuotation(double highestQuotation){
		this.highestQuotation = highestQuotation;
	}
	
	public void setArrayLength(int arrayLength){
		this.arrayLength = arrayLength;
	}
	
		// price list
	public void setDiagnosticCheckPrice(double diagnosticCheckPrice){
		this.diagnosticCheckPrice = diagnosticCheckPrice;
	}
	
	public void setSoftwareInstallPrice(double softwareInstallPrice){
		this.softwareInstallPrice = softwareInstallPrice;
	}
	
	public void setVirusRemovalPrice(double virusRemovalPrice){
		this.virusRemovalPrice = virusRemovalPrice;
	}
	
	public void setScreenReplacementPrice(double screenReplacementPrice){
		this.screenReplacementPrice = screenReplacementPrice;
	}
	
	public void setStudentDiscountActual(double studentDiscountActual){
		this.studentDiscountActual = studentDiscountActual;
	}
	
		// total
	public void setQuotationTotal(double quotationTotal){
		this.quotationTotal = quotationTotal;
	}
	
	// compute
	
		// price
	public void computeQuotation(){
		quotationTotal = 0.0;
		if (serviceChoice.equals("1")){
			quotationTotal = quotationTotal + diagnosticCheckPrice;
		}
		else if (serviceChoice.equals("2")){
			quotationTotal = quotationTotal + softwareInstallPrice;
		}
		else if (serviceChoice.equals("3")){
			quotationTotal = quotationTotal + virusRemovalPrice;
		}
		else{
			quotationTotal = quotationTotal + screenReplacementPrice;
		}
	}
	
		// add service charge
	public void computeExpressCharge(){
		quotationTotal = quotationTotal + expressCharge;
	}
	
		// add student discount
	public void computeStudentDiscount(){
		studentDiscountActual = quotationTotal - (quotationTotal * 0.9);
		quotationTotal = quotationTotal * 0.9;
	}
	
		// combined value of quotations
	public void computeQuotationSum(){
		quotationSum = 0.0;
		
		for (int i = 0; i < savedQuotations.length; i++){
			quotationSum = quotationSum + savedQuotations[i];
		}
	}
	
		// mean average of stored quotations
	public void computeQuotationMean(){
		arrayLength = 0;
		
		for (int i = 0; i < savedQuotations.length; i++){
			if (savedQuotations[i] != 0.0){
				arrayLength = arrayLength + 1;
			}
		}
		
		quotationMean = (quotationSum / arrayLength);
	}
	
		// ascertain highest quotation
	public void selectHighestQuotation(){
		highestQuotation = 0.0;
		
		for (int i = 0; i < savedQuotations.length; i++){
			if (savedQuotations[i] > highestQuotation){
				highestQuotation = savedQuotations[i];
			}
		}
	}
	
	// get methods
	public double getQuotation(){
		return quotationTotal;
	}
	
	public double getStudentDiscount(){
		return studentDiscountActual;
	}
	
	public double getQuotationSum(){
		return quotationSum;
	}
	
	public double getQuotationMean(){
		return quotationMean;
	}
	
	public int getArrayLength(){
		return arrayLength;
	}
	
	public double getHighestQuotation(){
		return highestQuotation;
	}
}
