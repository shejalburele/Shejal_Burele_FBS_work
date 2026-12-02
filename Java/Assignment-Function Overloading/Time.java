class Time{
	int hr;
	int min;
	int sec;

	Time(int h,int m,int s){
		this.hr=h;
		this.min=m;
		this.sec=s;
	}

	void setHr(int h){
		this.hr=h;
	}

	void setMin(int m){
		this.min=m;
	}

	void setSec(int s){
		this.sec=s;
	}
	
	int getHr(){
		return this.hr;
	}

	int getMin(){
		return this.min;
	}

	int getSec(){
		return this.sec;
	}
}

class Operation{
	void addTime(Time t1,Time t2){
		int sec=t1.getSec() + t2.getSec();
		int min=t1.getMin() + t2.getMin();
		int hr=t1.getHr() + t2.getHr();

		if(sec>=60){
			min++;
			sec=sec-60;
		}

		if(min>=60){
			hr++;
			min=min-60;
		}
	
		hr=hr%24;

		System.out.printf("%02d:%02d:%02d \n",hr,min,sec);
		}

	void addTime(Time t1,int integer,char choice){
		int hr=t1.getHr();
		int min=t1.getMin();
		int sec=t1.getSec();

		if(choice=='h'){
			hr=integer + hr;
		}
		
		if(choice=='m'){
			min=integer + min;
		}

		if(choice=='s'){
			sec=integer + sec;
		}

		if(sec>=60){
			sec=sec-60;
			min++;
		}

		if(min>=60){
			min=min-60;
			hr++;
		}

		hr=hr%24;
		
		System.out.printf("%02d:%02d:%02d \n",hr,min,sec);
	}


}

class Test{
	public static void main(String[] args){
		Time t1;
		t1=new Time(9,23,51);

		Time t2;
		t2=new Time(2,38,41);

		Operation o;
		o=new Operation();
		o.addTime(t1,t2);

		o.addTime(t1,5,'h');
		o.addTime(t1,5,'m');
		o.addTime(t1,5,'s');
}
}

		
	