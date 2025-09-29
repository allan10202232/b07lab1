import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Polynomial{
	public double []coe;
	private static final double EPSILON = 1e-9;
	public int []exp;
	
	public Polynomial(){
		this.coe = new double[]{0.0};
		this.exp = new int[]{0};
	}
	
	public Polynomial(double []poly, int []exp){
		this.coe = poly;
		this.exp = exp;
	}

	public Polynomial add(Polynomial a){
		int n = this.exp.length;
		int m = a.exp.length;

		
		double[] tempCoe = new double[n + m];
		int[] tempExp = new int[n + m];
		int size = 0;

		for (int i = 0; i < n; i++) {
			tempCoe[size] = this.coe[i];
			tempExp[size] = this.exp[i];
			size++;
		}

		for (int i = 0; i < m; i++) {
			boolean merged = false;
			for (int j = 0; j < size; j++) {
				if (a.exp[i] == tempExp[j]) { 
					tempCoe[j] += a.coe[i];
					merged = true;
					break;
				}
			}
			if (!merged) { 
				tempCoe[size] = a.coe[i];
				tempExp[size] = a.exp[i];
				size++;
			}
		}

		double[] resCoe = new double[size];
		int[] resExp = new int[size];
		for (int i = 0; i < size; i++) {
			resCoe[i] = tempCoe[i];
			resExp[i] = tempExp[i];
		}

		for (int i = 0; i < size - 1; i++) {
			for (int j = i + 1; j < size; j++) {
				if (resExp[i] < resExp[j]) { 
					int tmpExp = resExp[i];
					resExp[i] = resExp[j];
					resExp[j] = tmpExp;

					double tmpCoe = resCoe[i];
					resCoe[i] = resCoe[j];
					resCoe[j] = tmpCoe;
				}
			}
		}

		return new Polynomial(resCoe, resExp);
}



	public double evaluate(double value){
		double outcome = 0.0;
		for(int i = 0; i < this.coe.length; i++){
			outcome += this.coe[i]*( Math.pow(value,this.exp[i]) );
		}
		return outcome;
	}
	
	public boolean hasRoot(double x) {
        	return Math.abs(evaluate(x)) < EPSILON; 
    }

	public Polynomial multiply(Polynomial b){
		Polynomial result = new Polynomial(new double[0], new int[0]);
		int num = b.exp.length;
		for (int i=0; i<this.exp.length; i++){
			double[] tempCoe = new double[num];
			int[] tempExp = new int[num];
			for(int j=0; j<num; j++){
				tempCoe[j] = this.coe[i] * b.coe[j];
				tempExp[j] = this.exp[i] + b.exp[j];
			}
			Polynomial tempPoly = new Polynomial(tempCoe, tempExp);
			result = result.add(tempPoly);
		}
		return result;
	}

	public Polynomial(File file) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(file));
        String line = br.readLine().trim();
        br.close();

        if (line.charAt(0) != '+' && line.charAt(0) != '-') {
            line = "+" + line; 
        }

        String[] terms = line.split("(?=[+-])");

        List<Double> coeffs = new ArrayList<>();
        List<Integer> exps = new ArrayList<>();

        for (String term : terms) {
            if (term.isEmpty()) continue;

            double coeff;
            int exponent;

            if (term.contains("x")) {
                String[] parts = term.split("x");

                String coeffStr = parts[0];
                if (coeffStr.equals("+") || coeffStr.equals("")) coeff = 1;
                else if (coeffStr.equals("-")) coeff = -1;
                else coeff = Double.parseDouble(coeffStr);

                exponent = (parts.length > 1 && !parts[1].isEmpty())
                         ? Integer.parseInt(parts[1])
                         : 1; 
            } else {
                coeff = Double.parseDouble(term);
                exponent = 0;
            }

            coeffs.add(coeff);
            exps.add(exponent);
        }

        this.coe = new double[coeffs.size()];
        this.exp = new int[exps.size()];
        for (int i = 0; i < coeffs.size(); i++) {
            this.coe[i] = coeffs.get(i);
            this.exp[i] = exps.get(i);
        }
    }

	public void saveToFile(String filename) throws IOException {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < coe.length; i++) {
            double c = coe[i];
            int e = exp[i];

            if (c == 0) continue;

            if (sb.length() == 0) {
                sb.append(c < 0 ? "-" : "");
            } else {
                sb.append(c < 0 ? "-" : "+");
            }

            double absC = Math.abs(c);

            if (!(absC == 1 && e != 0)) {
                sb.append(absC % 1 == 0 ? (int)absC : absC); 
            }

            if (e > 0) {
                sb.append("x");
                if (e > 1) sb.append(e);
            }
        }

        FileWriter fw = new FileWriter(filename);
        fw.write(sb.toString());
        fw.close();
	}
}