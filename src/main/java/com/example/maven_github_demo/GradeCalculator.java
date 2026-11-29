package com.example.maven_github_demo;

public class GradeCalculator 
{ 
	public static int calculateTotal(int m1, int m2, int m3) 
	{ 
		if(isPositive(m1 + m2 + m3))
			return m1 + m2 + m3; 
		else
			return 0;
		}
	public static double calculateAverage(int m1, int m2, int m3) 
	{ 
		return calculateTotal(m1, m2, m3) / 3.0;
		} 
	public static boolean isPass(double average)
	{ 
		return average >= 42.0; 
	} 
	public static boolean isPositive(int number) {
		
        if (number > 0) {
            return true;
        } else if(number < 0){
            return false;
        }
        else if(number > 0){
            return true;
        }
        else {
        	return false;
        }
        
    }
	public void unusedVariable() {
	    int unused = 100;
	}

	public static void main(String[] args)
	{ 
		int m1 = 75, m2 = 68, m3 = 82;
		int total = calculateTotal(m1, m2, m3); 
		double average = calculateAverage(m1, m2, m3); 
		System.out.println("Total   : " + total); 
		System.out.println("Average : " + average);
		System.out.println("Result  : " + (isPass(average) ? "PASS" : "FAIL")); 
		} 
	} 
