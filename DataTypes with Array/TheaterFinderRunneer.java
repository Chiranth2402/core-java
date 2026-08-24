class TheaterFinderRunneer{
	public static void main(String[] args){
		
		String[] theatersOfNavagraha=TheaterFinder.getTheaterByMovieName("Navagraha");
		System.out.println("The length of the array is:"+theatersOfNavagraha.length);
		
		for(int i=0;i<theatersOfNavagraha.length;i++){
		System.out.println((i+1)+" " +theatersOfNavagraha[i]);
		}
		
		
		String[] theatersOfKantara=TheaterFinder.getTheaterByMovieName("Kantara");
		System.out.println("The length of the array is:"+theatersOfKantara.length);
		
		for(int i=0;i<theatersOfKantara.length;i++){
		System.out.println((i+1)+" " +theatersOfKantara[i]);
		}
		
		
		
		
		
	}
}