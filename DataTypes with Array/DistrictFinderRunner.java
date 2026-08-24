class DistrictFinderRunner{
	public static void main(String[] args){
		
		String[] numberOfDistrictsInUttarPradesh=DistrictFinder.findDistrictsByStateName("Uttar Pradesh");
		
		for(int i=0;i<numberOfDistrictsInUttarPradesh.length;i++){
		System.out.println((i+1)+" " +numberOfDistrictsInUttarPradesh[i]);
		}
		
		String[] numberOfDistrictsInKarnataka=DistrictFinder.findDistrictsByStateName("Karnataka");
		
		for(int i=0;i<numberOfDistrictsInKarnataka.length;i++){
		System.out.println((i+1)+" " +numberOfDistrictsInKarnataka[i]);
		}
	}
}