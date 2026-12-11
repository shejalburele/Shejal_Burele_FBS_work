
class Player {
	String name;
	int age;
	String country;
	int matchesPlayed;
	int jerseyNumber;
	
	Player() {
		this.name = "NA";
		this.age = 0;
		this.country = "NA";
		this.matchesPlayed = 0;
		this.jerseyNumber = 0;
	}

	Player(String name, int age, String country, int matchesPlayed, int jerseyNumber) {
		this.name = name;
		this.age = age;
		this.country = country;
		this.matchesPlayed = matchesPlayed;
		this.jerseyNumber = jerseyNumber;
	}

	String getName() {
		return name;
	}

	void setName(String name) {
		this.name = name;
	}

	int getAge() {
		return age;
	}

	void setAge(int age) {
		this.age = age;
	}

	String getCountry() {
		return country;
	}

	void setCountry(String country) {
		this.country = country;
	}

	int getMatchesPlayed() {
		return matchesPlayed;
	}

	void setMatchesPlayed(int matchesPlayed) {
		this.matchesPlayed = matchesPlayed;
	}

	int getJerseyNumber() {
		return jerseyNumber;
	}

	void setJerseyNumber(int jerseyNumber) {
		this.jerseyNumber = jerseyNumber;
	}
	
	void play() {
		System.out.println("player plays a game");
	}
	
	void display() {
		System.out.println("name is: " + this.name);
		System.out.println("age is: " + this.age);
		System.out.println("country is: " + this.country);
		System.out.println("matches playes is: " + this.matchesPlayed);
		System.out.println("jersey number is: " + this.jerseyNumber);
	}
	
}

class CricketPlayer extends Player{
	int totalRuns;
	int totalWickets;
	String battingStyle;
	String bowlingStyle;
	
	CricketPlayer() {
		super();
		this.totalRuns = 0;
		this.totalWickets = 0;
		this.battingStyle = "NA";
		this.bowlingStyle = "NA";
	}

	CricketPlayer(String name, int age, String country, int matchesPlayed, int jerseyNumber, int totalRuns, int totalWickets, String battingStyle, String bowlingStyle) {
		super(name,age,country,matchesPlayed,jerseyNumber);
		this.totalRuns = totalRuns;
		this.totalWickets = totalWickets;
		this.battingStyle = battingStyle;
		this.bowlingStyle = bowlingStyle;
	}

	int getTotalRuns() {
		return totalRuns;
	}

	void setTotalRuns(int totalRuns) {
		this.totalRuns = totalRuns;
	}

	int getTotalWickets() {
		return totalWickets;
	}

	void setTotalWickets(int totalWickets) {
		this.totalWickets = totalWickets;
	}

	String getBattingStyle() {
		return battingStyle;
	}

	void setBattingStyle(String battingStyle) {
		this.battingStyle = battingStyle;
	}

	String getBowlingStyle() {
		return bowlingStyle;
	}

	void setBowlingStyle(String bowlingStyle) {
		this.bowlingStyle = bowlingStyle;
	}
	
	void play() {
		System.out.println("cricket player plays a cricket");
	}
	
	void display() {
		super.display();
		System.out.println("total runs is: " + this.totalRuns);
		System.out.println("total wickets is: " + this.totalWickets);
		System.out.println("Batting style is: " + this.battingStyle);
		System.out.println("Bowling style is: " + this.bowlingStyle);
		}
}

class FootballPlayer extends Player{
	int totalGoals;
	String playingPosition;
	
	FootballPlayer() {
		super();
		this.totalGoals = 0;
		this.playingPosition = "NA";
	}

	FootballPlayer(String name, int age, String country, int matchesPlayed, int jerseyNumber, int totalGoals, String playingPosition) {
		super(name,age,country,matchesPlayed,jerseyNumber);
		this.totalGoals = totalGoals;
		this.playingPosition = playingPosition;
	}

	int getTotalGoals() {
		return totalGoals;
	}

	void setTotalGoals(int totalGoals) {
		this.totalGoals = totalGoals;
	}

	String getPlayingPosition() {
		return playingPosition;
	}

	void setPlayingPosition(String playingPosition) {
		this.playingPosition = playingPosition;
	}
	
	void play() {
		System.out.println("football player plays a football");
	}
	
	void display() {
		super.display();
		System.out.println("total goals is: " + this.totalGoals);
		System.out.println("playing position is: " + this.playingPosition);
	}
	
}

class Test3{
	public static void main(String[] args) {
		Player p1=new Player("dhoni",45,"india",10,7);
		p1.display();
		p1.play();
		p1=new CricketPlayer("virat",35,"india",5,18,90,3,"left-hand","rigth-hand");
		p1.display();
		p1.play();
		p1=new FootballPlayer("messi",55,"uk",15,2,5,"defender");
		p1.display();
		p1.play();
	}
}
