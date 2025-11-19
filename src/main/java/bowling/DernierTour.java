package bowling;

public class DernierTour extends Tour{
    private int quillesTroisiemeLancer = 0;

    DernierTour() {
        super();
        this.suivant = null;
		this.numero = 10;
	}

	void enregistreLancer(int quillesAbattues) {
		if (quillesAbattues < 0) {
			throw new IllegalArgumentException("Ne peut pas être négatif");
		}
		boulesLancees++;
		switch (boulesLancees) {
			case 1:
				quillesAbattuesLancer1 = quillesAbattues;
				break;
			case 2:
				quillesAbattuesLancer2 = quillesAbattues;
				break;
			case 3:
				quillesTroisiemeLancer = quillesAbattues;
				break;
			default:
				throw new IllegalStateException("Trop de lancers dans le dernier tour");
		}
	}

    int scoreCumule() {
		return quillesAbattuesLancer1 + quillesAbattuesLancer2 + quillesTroisiemeLancer;
	}

    int bonusPourStrike() {
		return quillesAbattuesLancer1 + quillesAbattuesLancer2;
	}

    public boolean estTermine() {
	    if (estUnStrike() || estUnSpare()) {
            return boulesLancees == 3;
        } else {
            return boulesLancees == 2;
        }
	}

    public String toString() {
		return super.toString() + ", Troisième lancer: " + quillesTroisiemeLancer;
	}
}
