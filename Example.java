import java.util.*;
class Example{
	public static void main(String args[]){
		Scanner input=new Scanner(System.in);
		System.out.println("                                        __   ______             __   ");
		System.out.println("                                       |  \\ /      \\           |  \\");
		System.out.println("                                        \\$$|  $$$$$$\\  ______  | $$  _______");
		System.out.println("                                       |  \\| $$   \\$$ |      \\ | $$ /       \\");
		System.out.println("                                       | $$| $$        \\$$$$$$\\| $$|  $$$$$$$");
		System.out.println("                                       | $$| $$   __  /      $$| $$| $$");
		System.out.println("                                       | $$| $$__/  \\|  $$$$$$$| $$| $$_____");
		System.out.println("                                       | $$ \\$$    $$ \\$$    $$| $$ \\$$     \\");
		System.out.println("                                        \\$$  \\$$$$$$   \\$$$$$$$ \\$$  \\$$$$$$$");
		System.out.println("");
		System.out.println("");
		System.out.println("   _   _                       _                        _____                                          _   ");
		System.out.println("  | \\ | |                     | |                      / ____|                                        | |    ");
		System.out.println("  |  \\| |  _   _   _ __ ___   | |__     ___   _ __    | |        ___    _ __   __    __   ___   _ __  | |_    ___   _ __");
		System.out.println("  | . ' | | | | | | '_ ' _ \\  | '_ \\   / _ \\ | '__|   | |       / _ \\  | '_ \\  \\ \\  / /  / _ \\ | '__| | __|  / _ \\ | '__|  ");
		System.out.println("  | |\\  | | |_| | | | | | | | | |_) | |  __/ | |      | |____  | (_) | | | | |  \\ \\/ /  |  __/ | |    | |_  |  __/ | |");
		System.out.println("  |_| \\_|  \\__,_| |_| |_| |_| |_.__/   \\___| |_|       \\_____|  \\___/  |_| |_|   \\__/    \\___| |_|     \\__|  \\___| |_|");
		System.out.println("");
		System.out.println("============================================================================================================================");
		System.out.println("");
		System.out.println("");
		System.out.println("");

		System.out.println("        [01] Decimal Converter");
		System.out.println("");
		System.out.println("        [02] Binary Converter");
		System.out.println("");
		System.out.println("        [03] Octal Converter");
		System.out.println("");
		System.out.println("        [04] Hexdecimal Converter");
		System.out.println("");
		System.out.println("        [05] Roman Number Converter");
		System.out.println("");
		System.out.println("");

		char home = 'y';

		do {
			System.out.println("");
			System.out.print("Enter Option -> ");
			int opt = input.nextInt();

			if (opt==1) {
			
				char inputAgain = 'n';
				do {
					System.out.println("");
					System.out.println("+--------------------------------------------+");
					System.out.println("|            Decimal Converter               |");
					System.out.println("+--------------------------------------------+");
					System.out.print("");
					System.out.println("");

					System.out.print("Enter a Decimal number: ");
					int decimal = input.nextInt();
					System.out.println("");

					if (decimal <= 0) {
						System.out.println("        Invalid input...");
						System.out.println("");

						System.out.print("Do you want to input a number again (Y/N)-> ");
						inputAgain = input.next().charAt(0);
						System.out.println("");

					} else {
						inputAgain = 'n';
						int rem = 0;
						String bstr = "";
						String ostr = "";
						String hstr = "";
	
						int tdecimal = decimal;
						while (tdecimal != 0) {
							rem = tdecimal % 2;
							tdecimal = tdecimal / 2;
							bstr = rem + bstr;
						}
						System.out.println("Binary number      : " + bstr);
	
						tdecimal = decimal;
						while (tdecimal != 0) {
							rem = tdecimal % 8;
							tdecimal = tdecimal / 8;
							ostr = rem + ostr;
						}
						System.out.println("Octal number       : " + ostr);

						tdecimal = decimal;
						while (tdecimal != 0) {
							rem = tdecimal % 16;
							tdecimal = tdecimal / 16;
							switch (rem) {
								case 10:
									hstr = "A" + hstr;
									break;
								case 11:
									hstr = "B" + hstr;
									break;
								case 12:
									hstr = "C" + hstr;
									break;
								case 13:
									hstr = "D" + hstr;
									break;
								case 14:
									hstr = "E" + hstr;
									break;
								case 15:
									hstr = "F" + hstr;
									break;
								default:
									hstr = rem + hstr;
									break;
							}
						}
						System.out.println("Hexadecimal number : " + hstr);
						System.out.println("");

					}

				} while (inputAgain == 'y' || inputAgain == 'Y');




			
			}else if (opt ==2){
				char inputAgain = 'n';
				do {
					System.out.println("");
					System.out.println("+--------------------------------------------+");
					System.out.println("|             Binary Converter               |");
					System.out.println("+--------------------------------------------+");
					System.out.println("");
					System.out.println("");

					System.out.print("Enter a Binary number: ");
					int binary = input.nextInt();
					System.out.println("");

					String Sbinary = Integer.toString(binary);
					boolean isnotValid = false;

					for (int i = 0; i < Sbinary.length(); i++) {
						char ch = Sbinary.charAt(i);
						if (ch != '0' && ch != '1') {
							isnotValid = true;

						}
					}

					if (isnotValid) {
						System.out.println("        Invalid input...");
						System.out.println("");

						System.out.print("Do you want to input a number again (Y/N)-> ");
						inputAgain = input.next().charAt(0);
						System.out.println("");


					} else {
						inputAgain = 'n';
						int decimal = 0;
						int power = 0;
						int temp = binary;
						String ostr = "";
						String hstr = "";
						int rem;

						while (temp != 0) {
							rem = temp % 10;
							decimal += rem * Math.pow(2, power);
							temp /= 10;
							power++;
						}
						System.out.println("Decimal number     : " + decimal);

						int tdecimal = decimal;
						while (tdecimal != 0) {
							rem = tdecimal % 8;
							tdecimal = tdecimal / 8;
							ostr = rem + ostr;
						}
						System.out.println("Octal number       : " + ostr);

						tdecimal = decimal;
						while (tdecimal != 0) {
							rem = tdecimal % 16;
							tdecimal = tdecimal / 16;
							switch (rem) {
								case 10:
									hstr = "A" + hstr;
									break;
								case 11:
									hstr = "B" + hstr;
									break;
								case 12:
									hstr = "C" + hstr;
									break;
								case 13:
									hstr = "D" + hstr;
									break;
								case 14:
									hstr = "E" + hstr;
									break;
								case 15:
									hstr = "F" + hstr;
									break;
								default:
									hstr = rem + hstr;
									break;
							}
						}
						System.out.println("Hexadecimal number : " + hstr);
						System.out.println("");

					}

				} while (inputAgain == 'y' || inputAgain == 'Y');





			}else if (opt ==3){
				char inputAgain = 'n';
				do {
					System.out.println("");
					System.out.println("+--------------------------------------------+");
					System.out.println("|              Octal Converter               |");
					System.out.println("+--------------------------------------------+");
					System.out.println("");
					System.out.println("");

					System.out.print("Enter an Octal number: ");
					int octal = input.nextInt();
					System.out.println("");


					String Soctal = Integer.toString(octal);
					boolean isnotValid = false;

					for (int i = 0; i < Soctal.length(); i++) {
						char ch = Soctal.charAt(i);
						if (ch < '0' || ch > '7') {
							isnotValid = true;

						}
					}

					if (isnotValid) {
						System.out.println("        Invalid input...");
						System.out.println("");

						System.out.print("Do you want to input a number again (Y/N)-> ");
						inputAgain = input.next().charAt(0);
						System.out.println("");


					} else {
						inputAgain = 'n';
						int decimal = 0;
						int power = 0;
						int temp = octal;
						String bstr = "";
						String hstr = "";
						int rem;

						while (temp != 0) {
							rem = temp % 10;
							decimal += rem * Math.pow(8, power);
							temp /= 10;
							power++;
						}
						System.out.println("Decimal number     : " + decimal);
	
						int tdecimal = decimal;
						while (tdecimal != 0) {
							rem = tdecimal % 2;
							tdecimal = tdecimal / 2;
							bstr = rem + bstr;
						}
						System.out.println("Binary number      : " + bstr);


						tdecimal = decimal;
						while (tdecimal != 0) {
							rem = tdecimal % 16;
							tdecimal = tdecimal / 16;
							switch (rem) {
								case 10:
									hstr = "A" + hstr;
									break;
								case 11:
									hstr = "B" + hstr;
									break;
								case 12:
									hstr = "C" + hstr;
									break;
								case 13:
									hstr = "D" + hstr;
									break;
								case 14:
									hstr = "E" + hstr;
									break;
								case 15:
									hstr = "F" + hstr;
									break;
								default:
									hstr = rem + hstr;
									break;
							}
						}
						System.out.println("Hexadecimal number : " + hstr);
						System.out.println("");

					}
				} while (inputAgain == 'y' || inputAgain == 'Y');




			}else if (opt ==4){
				char inputAgain = 'n';
				do {
					System.out.println("");
					System.out.println("+--------------------------------------------+");
					System.out.println("|            HexaDecimal Converter           |");
					System.out.println("+--------------------------------------------+");
					System.out.println("");
					System.out.println("");

					input.nextLine();

					System.out.print("Enter an HexaDecimal number: ");
					String hexDecimal = input.nextLine();
					System.out.println("");

					boolean isNotValid = false;

					for (int i = 0; i < hexDecimal.length(); i++) {
						char ch = hexDecimal.charAt(i);
						if (!((ch >= '0' && ch <= '9') || (ch >= 'A' && ch <= 'F')|| (ch >= 'a' && ch <= 'f'))) {
							isNotValid = true;
							break;
						}
					}

					if (isNotValid) {
						System.out.println("Invalid input...");
						System.out.println("");
						System.out.print("Do you want to input a number again (Y/N)-> ");
						inputAgain = input.next().charAt(0);
						input.nextLine(); 
						System.out.println("");

					} else {
						inputAgain = 'n';

						int decimal = Integer.parseInt(hexDecimal, 16);
						System.out.println("Decimal number     : " + decimal);
				

						inputAgain = 'n';
						int rem = 0;
						String bstr = "";
						String ostr = "";
	
						int tdecimal = decimal;
						while (tdecimal != 0) {
							rem = tdecimal % 2;
							tdecimal = tdecimal / 2;
							bstr = rem + bstr;
						}
						System.out.println("Binary number      : " + bstr);
	
						tdecimal = decimal;
						while (tdecimal != 0) {
							rem = tdecimal % 8;
							tdecimal = tdecimal / 8;
							ostr = rem + ostr;
						}
						System.out.println("Octal number       : " + ostr);
						System.out.println("");

					}


				} while (inputAgain == 'y' || inputAgain == 'Y');



			}else if (opt ==5){

			System.out.println("");
			System.out.println("+-------------------------------------------------+");
			System.out.println("|             Roman Number Converter              |");
			System.out.println("+-------------------------------------------------+");
			System.out.println("");
			System.out.println("");

			System.out.print("          [01] Decimal number to Roman Number Converter");
			System.out.println("");
			System.out.print("          [02] Roman number to Decimal Number Converter");
			System.out.println("");
			System.out.println("");
			System.out.print("Enter an option: ");
			int Ropt = input.nextInt();
			System.out.println("");

			if (Ropt ==1){

				String roman = "";
				char inputAgain = 'n';

				do {

					System.out.println("+-------------------------------------------------+");
					System.out.println("|    Decimal Number to Roman Number Converter     |");
					System.out.println("+-------------------------------------------------+");

					System.out.println("");
					System.out.print("Enter a Decimal number : ");
					int decimal = input.nextInt();
						

					if (decimal <= 0) {
						System.out.println("        Invalid input...");
						System.out.println("");

						System.out.print("Do you want to input a number again (Y/N)-> ");
						inputAgain = input.next().charAt(0);
						System.out.println("");


					}else{
						int thousan= decimal/1000;
						decimal %= 1000;
						while(thousan>0){
							roman+="M";
							thousan--;
						}

						int hundr= decimal/100;
						decimal %= 100;

						if (hundr==9){
							roman+="CM";
						}else if(hundr>=5){
							roman +="D";
							while (hundr>5){
								roman +="C";
								hundr --;
							}
						}else if (hundr==4){
							roman+= "CD";
						}else{
							while (hundr>0){
								roman+="C";
								hundr--;
							}
						}

						int tens = decimal/10;
						decimal %= 10;
						if (tens==9){
							roman+="XC";
						}else if(tens>=5){
							roman += "L";
							while (tens > 5){
								roman+= "X";
								tens--;
							}
						}else if (tens==4){
							roman+="XL";
						}else{
							while (tens > 0){
								roman+= "X";
								tens--;
							}
						}

						if (decimal == 9){
							roman+= "IX";
						}else if (decimal >=5){
							roman += "V";
							while (decimal > 5){
								roman += "I";
								decimal --;
							}
						}else if (decimal == 4) {
							roman += "IV";
						}else{
							while (decimal>0){
								roman += "I";
								decimal--;
							}
						}

						System.out.println("        Roman numeral: "+ roman);
					}

				} while (inputAgain == 'y' || inputAgain == 'Y');



			} else if (Ropt ==2) {

				char inputAgain = 'n';


					System.out.println("+-------------------------------------------------+");
					System.out.println("|    Roman Number to Decimal Number Converter     |");
					System.out.println("+-------------------------------------------------+");

					System.out.println("");
					System.out.print("Enter a Roman number : ");
					input.nextLine(); 
					String roman = input.nextLine();

					int tdecimal = 0;
					int pvalue = 0;
					int cvalue = 0;

					for (int i = roman.length() - 1; i >= 0; i--) {

						char charac = roman.charAt (i);

						switch (charac) {
							case 'I' :
								cvalue = 1;
								break;
							case 'V' :
								cvalue = 5;
								break;
							case 'X' :
								cvalue = 10;
								break;
							case 'L' :
								cvalue = 50;
								break;
							case 'C' :
								cvalue = 100;
								break;
							case 'D' :
								cvalue = 500;
								break;
							case 'M' :
								cvalue = 1000;
								break;

						}

						if (cvalue < pvalue) {
							tdecimal -= cvalue;
						} else {
							tdecimal += cvalue;
						}
							pvalue = cvalue;
					}


				System.out.println("        Decimal number: " + tdecimal);


				System.out.println("");
				System.out.print("Do you want to input a number again (Y/N)-> ");
				inputAgain = input.next().charAt(0);
				System.out.println("");

				
				}

			}

		System.out.println("");
		System.out.print("Do you want to go to homepage (Y/N)-> ");
		home = input.next().charAt(0);
		input.nextLine();
		System.out.println("");

		} while (home == 'y' || home == 'Y');
	}
}
