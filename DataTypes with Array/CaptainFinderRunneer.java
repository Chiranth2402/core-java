class CaptainFinderRunneer{
	public static void main(String[] args){
		
		String[] captainAndViceCaptainOfIndia=CaptainFinder.getCaptainAndViceCaptain("India");
		System.out.println("The length of the array is:"+captainAndViceCaptainOfIndia.length);
		
		
		for(int i=0;i<captainAndViceCaptainOfIndia.length;i++){
		System.out.println((i+1)+" " +captainAndViceCaptainOfIndia[i]);
		}
		
		
		String[] captainAndViceCaptainOfAustrelia=CaptainFinder.getCaptainAndViceCaptain("Austrelia");
		System.out.println("The length of the array is:"+captainAndViceCaptainOfAustrelia.length);
		
		for(int i=0;i<captainAndViceCaptainOfAustrelia.length;i++){
		System.out.println((i+1)+" " +captainAndViceCaptainOfAustrelia[i]);
		}
	}
}
		