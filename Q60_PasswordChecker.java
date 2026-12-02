package Q51_Q60;

/*
 * <Coder>Ai Sugita
 * <Last update>02/12/2026
 * <description>
 * 	This is a Password strength check application.
 *  need to be more than 8 letters
 * 	need to include at least one capital letter
 *  need to include at least one lower letter
 *  need to include numbers
 *   need to include special letter such as !@#$%^&* 
*/
	 



public class Q60_PasswordChecker {
	
	static int strengthLevel = 0;
	static String[] strengthList = new String[5];
	
	public static void main(String[] args) {

		checkStrengthOfPassword("Password");
		checkStrengthOfPassword("passWord2026");
		checkStrengthOfPassword("p@ssWord2026");
		checkStrengthOfPassword("abc");
	
	}//main method
	

	
	//method to check the password is more the 8characters or not return boolean
	static boolean isMoreThan8Letter(String passWord) {
		if(passWord.length() > 8) {
			strengthLevel++;
			strengthList[0]= "X";
			return true;
		}
		else {
			strengthList[0]=" ";
			return false;
		}
	}
	
	//method to check if password contains capital at least one
	static boolean hasCapitalLetter(String passWord){
		
		boolean hasUpperCase = false;
		
		for(int i=0; i < passWord.length(); i++) {
			char c = passWord.charAt(i);
			
			if(Character.isUpperCase(c)) {
				strengthLevel++;
				hasUpperCase = true;
				strengthList[1] ="X";
				break;
			}else {
				hasUpperCase = false;
				strengthList[1] = " ";
			}//if_else clause
		}//end_for loop
		
		return hasUpperCase;
	}//end method
	
	//method to check if password contains lower case at least one
		static boolean hasLowerLetter(String passWord){
			
			boolean haslowerCase = false;
			
			for(int i=0; i < passWord.length(); i++) {
				char c = passWord.charAt(i);
				
				if(Character.isLowerCase(c)) {
					strengthLevel++;
					haslowerCase = true;
					strengthList[2] = "X";
					break;
				}else {
					haslowerCase = false;
					strengthList[2] = " ";
				}//if_else clause
			}//end_for loop
			
			return haslowerCase;
		}//end method
	
		
	//method to check if password contains a number
		static boolean hasNumber(String passWord){
			
			boolean hasNumber = false;
			
			for(int i=0; i < passWord.length(); i++) {
				char c = passWord.charAt(i);
				
				if(c =='0'|| c == '1' || c=='2' || c=='3'||c=='4'||c=='5'||c=='6'||c=='7'||c=='8'||c=='9') {
					strengthLevel++;
					hasNumber = true;
					strengthList[3]="X";
					break;
				}else {
					hasNumber = false;
					strengthList[3]=" ";
				}//if_else clause
			}//end_for loop
			
			return hasNumber;
		}//end method

		//method to check if password contains a special letter
		static boolean hasSpecialLetter(String passWord){
			
			boolean hasSpecialLetter = false;
			
			for(int i=0; i < passWord.length(); i++) {
				char c = passWord.charAt(i);
				
				if(c =='!'|| c == '@' || c=='#' || c=='$'||c=='%'||c=='^'||c=='&'||c=='*'||c=='-'||c=='_') {
					strengthLevel++;
					hasSpecialLetter = true;
					strengthList[4]="X";
					break;
				}else {
					hasSpecialLetter = false;
					strengthList[4]=" ";
				}//if_else clause
			}//end_for loop
			
			return hasSpecialLetter;
		}//end method

		//method to display Strength level using switch
		static String displayStrengthLevel(int strengthLevel) {
			switch(strengthLevel) {
				case 5:
					return "Very strong (" +strengthLevel +"/5)" ;
				case 4:
					return "Strong (" + strengthLevel + "/5)";
				case 3:
					return "Moderate ("+ strengthLevel + "/5)";
				case 2:
					return "Weak ("+ strengthLevel + "/5)";
				case 1:
					return "Very Weak ("+ strengthLevel + "/5)";
				default:
					return "Unknown - error occured.";
			}//end_switch
		}//end method
		
		
		static String toString(String[] checkList) {
			String template = "[{key1}] More than 8 letters, [{key2}]Capital Letter, [{key3}]Lower Letter, [{key4}]Numbers, [{key5}]Special Letter ";
			for(int i = 0; i<checkList.length;i++) {
				template = template.replace("{"+"key"+(i+1)+"}", checkList[i]);
			}
			return template;
		}//method
		
		static void checkStrengthOfPassword(String password) { 
			//reset static values
			strengthLevel = 0;
			strengthList = new String[5];
			
			//Call methods to check password strength
			isMoreThan8Letter(password);
			hasCapitalLetter(password);
			hasLowerLetter(password);
			hasNumber(password);
			hasSpecialLetter(password);
			
			//Display result
			System.out.println("---Password strength check---");
			System.out.print(password + " -> ");
			System.out.println(displayStrengthLevel(strengthLevel));
			String[] checkList = strengthList;
			System.out.println(toString(checkList));
			System.out.println("--------------------------");
			
		}
		
}//class
