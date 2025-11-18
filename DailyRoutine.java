class DailyRoutine {

	public static void main(String[] args) {
		var alarm = true;
		var bath = true;
		var breakfast = true;
		var learn = true;
		var sleep = true;
		
		if (alarm) {
			System.out.println("Wake Up");
		} else {
			System.out.println("Don't Wake Up");
		}
		System.out.println("GO TO BATH ROOM");
		
		if (bath) {
			System.out.println("Bath");
		} else {
			System.out.println("Don't Bath");
		}
		
		System.out.println("BreakFast is Ready");
		
		if(breakfast) {
			System.out.println("Eat");
		} else {
			System.out.println("Don't Eat");
		}
		
		System.out.println("NEED TO LEARN");
		
		if(learn) {
			System.out.println("Come To College");
		} else {
			System.out.println("Don't Go To College");
		}
		
		System.out.println("WANT TO SLEEP");
		
		if(sleep) {
			System.out.println("Go To Sleep");
		} else {
			System.out.println("Don't Go To Sleep");
		}
	}

}
