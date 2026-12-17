import java.util.*; // for math functions

// IMPORTANT: This probalem assumes that the mass takes up negligable space.
public class Main {

    static float gravity = 10.0f; // m/s^2
    static float currentEnergy = 2.4f; // J
    static float mass = 0.05f; // kg
    static float springConstant = 120f; // N/M
    static float absolutePosition = 0.05f; // bounded by 0m and 1m.
    static boolean first = true;
    static float frictionConstant = 0.3f;
    static float fGravity, fNormal = mass * gravity;
    static float fFriction = fNormal * frictionConstant;
    static boolean fromLeft = true;
    static boolean completed = false;

    static final float firstSpringAbsPosition = 0.25f;
    static final float secondSpringAbsPosition = 0.75f;


    static void statusCheck() {
        System.out.println("Current position: " + absolutePosition + "\n Current energy: "  + currentEnergy);
    }

    static void  calculateEnergyLostFromFriction(float displacement) {
        float wFriction = fFriction * Math.abs(displacement);

        if (currentEnergy < wFriction) {
            // What displacement can we make with the energy we have left?
            float displacementWeCanMake = currentEnergy / fFriction;
            currentEnergy = 0;
            absolutePosition += displacementWeCanMake  * displacement / Math.abs(displacement); // move in the direction of displacement
            completed = true;
            statusCheck();
        } else {
            currentEnergy -= wFriction;
            absolutePosition += displacement;
            statusCheck();
        }
    }

    static float calculateSpringCompression() {
        // We can do this with the current energy we have...

        float compression = (float) Math.sqrt((2f * currentEnergy) / springConstant);
        return compression;
    }

    static float simulation() { // returns where the mass will end up exactly.


        if (first) {

            // We start being compressed 20cm into the spring. Our absolute position is thus 5cm.
            absolutePosition = 0.05f; // 0.05 m!!!

            // From the spring equation, our energy is 2.4J
            currentEnergy = 2.4f;

            // Recall that we are compressed 0.2 m. Thus, 

            calculateEnergyLostFromFriction(0.2f);

            // Wow look at that! 

            fromLeft = true;

            float displacementToNextSpring = secondSpringAbsPosition - absolutePosition;

            calculateEnergyLostFromFriction(displacementToNextSpring);

            if (completed) {
                return absolutePosition;
            } else {
                if (displacementToNextSpring > 0) {
                    // We have ended up at the right.
                    fromLeft = false;
                } else {
                    fromLeft = true;
                }
                first = false;
                simulation();
            }

        } else {

            float displacementCompression = calculateSpringCompression();

            calculateEnergyLostFromFriction(displacementCompression);

            if (completed) return absolutePosition;

            calculateEnergyLostFromFriction(-displacementCompression);

            if (completed) return absolutePosition;

            if (fromLeft) {
                float displacementToNextSpring = secondSpringAbsPosition - absolutePosition;
                calculateEnergyLostFromFriction(displacementToNextSpring);
            } else {
                float displacementToNextSpring = firstSpringAbsPosition - absolutePosition;
                calculateEnergyLostFromFriction(displacementToNextSpring);
            }

            if (completed) return absolutePosition;

            fromLeft = !fromLeft;

            simulation();
        }

        return absolutePosition; // failsafe

    }


    public static void main(String[] args) {
        simulation();
    }
}