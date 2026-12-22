package cl.ufro.isoft.parking;

/**
 * Calculates the penalty for exceeding the maximum stay.
 */
public class PenaltyCalculator {

    public int calculate(int excessMinutes, boolean repeatOffender, boolean reservedZone) {
        int penalty = 0;
        if (excessMinutes > 0) {//1
            penalty = 5000;
            while (excessMinutes > 60 && penalty < 20000) {//1
                penalty += 3000;
                excessMinutes -= 60;
            }
            if (reservedZone) {//1
                penalty += 10000;
            } else if (repeatOffender) {//1
                penalty += 4000;
            }
        }
        return penalty;
        //Complejidad ciclomatica es 5
        // 4 + 1 = 5
    }
}
