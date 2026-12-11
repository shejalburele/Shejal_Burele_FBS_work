class Artist {
	String name;
	int age;
	
	Artist() {
		this.name = "NA";
		this.age = 0;
	}

	Artist(String name, int age) {
		this.name = name;
		this.age = age;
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
	
	void perform() {
		System.out.println("Artist performs an artistic activity");
	}
	
	void display() {
		System.out.println("name is: " + this.name);
		System.out.println("age is: " + this.age);
	}
}

class Painter extends Artist{
	String paintingStyle;
	String mediumUsed;
	int noOfPaintings;
	
	Painter() {
		super();
		this.paintingStyle = "NA";
		this.mediumUsed = "NA";
		this.noOfPaintings = 0;
	}

	Painter(String name, int age, String paintingStyle, String mediumUsed, int noOfPaintings) {
		super(name,age);
		this.paintingStyle = paintingStyle;
		this.mediumUsed = mediumUsed;
		this.noOfPaintings = noOfPaintings;
	}

	String getPaintingStyle() {
		return paintingStyle;
	}

	void setPaintingStyle(String paintingStyle) {
		this.paintingStyle = paintingStyle;
	}

	String getMediumUsed() {
		return mediumUsed;
	}

	void setMediumUsed(String mediumUsed) {
		this.mediumUsed = mediumUsed;
	}

	int getNoOfPaintings() {
		return noOfPaintings;
	}

	void setNoOfPaintings(int noOfPaintings) {
		this.noOfPaintings = noOfPaintings;
	}
	
	void perform() {
		System.out.println("painter performs painting");
	}
	
	void display() {
		super.display();
		System.out.println("painting style is: " + this.paintingStyle);
		System.out.println("mdium used is: " + this.mediumUsed);
		System.out.println("number of painting is: " + this.noOfPaintings);
	}
	
}

class Musician extends Artist{
	String instrument;
	String musicGenre;
	int noOfAlbums;
	
	Musician() {
		super();
		this.instrument = "NA";
		this.musicGenre = "NA";
		this.noOfAlbums = 0;
	}

	Musician(String name, int age, String instrument, String musicGenre, int noOfAlbums) {
		super(name,age);
		this.instrument = instrument;
		this.musicGenre = musicGenre;
		this.noOfAlbums = noOfAlbums;
	}

	String getInstrument() {
		return instrument;
	}

	void setInstrument(String instrument) {
		this.instrument = instrument;
	}

	String getMusicGenre() {
		return musicGenre;
	}

	void setMusicGenre(String musicGenre) {
		this.musicGenre = musicGenre;
	}

	int getNoOfAlbums() {
		return noOfAlbums;
	}

	void setNoOfAlbums(int noOfAlbums) {
		this.noOfAlbums = noOfAlbums;
	}
	
	void perform() {
		System.out.println("Musician performs by singing or playing instruments");
	}
	
	void display() {
		super.display();
		System.out.println("instrument is: " + this.instrument);
		System.out.println("music genre is: " + this.musicGenre);
		System.out.println(("number of albums is: " + this.noOfAlbums));
	}
}

class Actor extends Artist{
	String filmIndustry;
	int noOfMovies;
	
	Actor() {
		super();
		this.filmIndustry = "NA";
		this.noOfMovies = 0;
	}

	Actor(String name, int age, String filmIndustry, int noOfMovies) {
		super(name,age);
		this.filmIndustry = filmIndustry;
		this.noOfMovies = noOfMovies;
	}

	String getFilmIndustry() {
		return filmIndustry;
	}

	void setFilmIndustry(String filmIndustry) {
		this.filmIndustry = filmIndustry;
	}

	int getNoOfMovies() {
		return noOfMovies;
	}

	void setNoOfMovies(int noOfMovies) {
		this.noOfMovies = noOfMovies;
	}
	
	void perform() {
		System.out.println("Actor performs by acting in movies or dramas");
	}
	
	void display() {
		super.display();
		System.out.println("film industry is: " + this.filmIndustry);
		System.out.println("number of movies is: " + this.noOfMovies);
		
	}
}

class Test2{
	public static void main(String[] args) {
		Artist a1=new Artist("vishal mishra",45);
		a1.display();
		a1.perform();
		a1=new Painter("leonardo vinci",60,"abstract","waterpaint",55);
		a1.display();
		a1.perform();
		a1=new Musician("Arijit singh",40,"guitar","romantic",60);
		a1.display();
		a1.perform();
		a1=new Actor("salman khan",66,"bollywood",30);
		a1.display();
		a1.perform();
	}
}


