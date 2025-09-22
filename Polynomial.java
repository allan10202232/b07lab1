public class Polynomial{
	public double []coe;
	
	public Polynomial(){
		this.coe = new double[]{0.0};
	}
	
	public Polynomial(double []poly){
		this.coe = new double[poly.length];
		for(int i=0; i<poly.length;i++){
			this.coe[i] = poly[i];
		}
	}

	public Polynomial add(Polynomial a){
		int n=this.coe.length;
		int m=a.coe.length;
		int max = Math.max(n,m);
		double[] result = new double[max];
		for(int i=0; i<max; i++){
			 double c = (i < this.coe.length) ? this.coe[i] : 0;
           		 double b = (i <a.coe.length) ? a.coe[i] : 0;
           		 result[i] = c + b;			
		}
		
		return new Polynomial(result);
	}

	public double evaluate(double value){
		double outcome = 0.0;
		for(int i=0;i<this.coe.length;i++){
			outcome += this.coe[i]*(Math.pow(value,i));
		}
		return outcome;
	}
	
	public boolean hasRoot(double x) {
        	return Math.abs(evaluate(x)) < 1e-9; 
    	}

}