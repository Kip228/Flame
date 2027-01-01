package ru.kip.flame.util;

import static java.lang.Math.sin;
import static java.lang.Math.sqrt;

public class Trajectory {

    public static Point getFireTrajectory(int time, double phase, double power) {
        double t = (double) time / 20; // ticks -> seconds
        return new Point(
                power * sqrt(t) * sin(t * phase),
                power * sin(t * phase * phase )
        );
    }
}
