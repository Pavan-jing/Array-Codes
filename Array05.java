//WJP to declare and instantiate an array for different data types.Display elements of an array.

class Array05{

	public static void main(String[] args) {
	//int array
        int[] intArr=new int[5];
	
	System.out.println("Displaying the int array default content:");
	for(int e : intArr) {
           System.out.println(e);
	}

       //boolean array
       boolean[] boolArr=new boolean[5];
	
	System.out.println("Displaying the Boolean array default content:");
	for(boolean e : boolArr) {
           System.out.println(e);
	}
       
        //float array
       float[] floatArr=new float[5];
	
	System.out.println("Displaying the float array default content:");
	for(float e : floatArr) {
           System.out.println(e);
	}

        //char array
       char[] charArr=new char[5];
	
	System.out.println("Displaying the char array default content:");
	for(char e : charArr) {
           System.out.println(e);
	}

         //String array
       String[] stringArr=new String[5];
	
	System.out.println("Displaying the string array default content:");
	for(String e : stringArr) {
           System.out.println(e);
	}
   }
}
	 