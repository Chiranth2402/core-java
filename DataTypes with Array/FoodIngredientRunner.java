class FoodIngredientRunner{
	public static void main(String[] args){
		
	    String[] numberOfIngredientsToMakeBiriyani=FoodIngredient.findIngredientsByFood("Biriyani");
		System.out.println("The Number of Ingredients are:"+numberOfIngredientsToMakeBiriyani.length);
		
		for(int i=0;i<numberOfIngredientsToMakeBiriyani.length;i++){
		System.out.println((i+1)+" "+numberOfIngredientsToMakeBiriyani[i]);
		}	
	    String[] numberOfIngredientsToMakeFriedRice=FoodIngredient.findIngredientsByFood("Fried Rice");
		System.out.println("The Number of Ingredients are:"+numberOfIngredientsToMakeFriedRice.length);
		
		for(int i=0;i<numberOfIngredientsToMakeFriedRice.length;i++){
		System.out.println((i+1)+" "+numberOfIngredientsToMakeFriedRice[i]);
		}
}

}