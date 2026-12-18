package tableTalk;

import java.util.Set;

public class DesiDeckWeddingEdition {
	
	private int questioncount = 0;
	
	String[] questions = {
			"Who is most likely to fight over the guest list?",
			"Who is most likely to get married next?",
			"Who is most likely to cry before the Bride does?",
			"Who is most likely to have an arranged marriage?",
			"Who is most likely to crash a wedding?",
			"Who is most likely to be the first one on the dance floor?",
			"Who is most likely to say an embarssing speech?",
			"Who is most likely to judge everyones outfits at the wedding?",
			"Who is most likely to not know who half the guests are?",
			"Who is most likely to be late to every event?"};
	
	boolean[] used = new boolean[10];
	
	public DesiDeckWeddingEdition () {
		
	}


	public String MostLikelyTo() {
		
		if (questioncount >= questions.length) {
			return null;
		}
		
		int random = (int) (Math.random() * questions.length);
			

		while (used[random] == true) {
					random = (int)(Math.random() * questions.length);
				}
		
		
		used[random] = true;
		questioncount++;
		return questions[random];


		}
	

	}
