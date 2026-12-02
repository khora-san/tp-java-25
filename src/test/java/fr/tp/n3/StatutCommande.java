package fr.tp.n3;

public enum StatutCommande {
    EN_ATTENTE {
        public boolean peutPasserA(StatutCommande suivant) {
            return suivant == EXPEDIEE || suivant == ANNULEE;
        }

        public boolean estTerminal() {
            return false;
        }
    },
    EXPEDIEE {
        public boolean peutPasserA(StatutCommande suivant) {
            return suivant == LIVREE;
        }

        public boolean estTerminal() {
            return false;
        }
    },
    LIVREE {
        public boolean peutPasserA(StatutCommande suivant) {
            return false;
        }

        public boolean estTerminal() {
            return true;
        }
    },
    ANNULEE {
        public boolean peutPasserA(StatutCommande suivant) {
            return false;
        }

        public boolean estTerminal() {
            return true;
        }
    };

}
