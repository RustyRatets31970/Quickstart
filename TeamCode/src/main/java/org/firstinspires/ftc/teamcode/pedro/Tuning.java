package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.tuning.autotune.Procedure;
import com.pedropathing.tuning.autotune.Tuner;

import org.firstinspires.ftc.teamcode.pedro.procedures.MecanumTuner;

public class Tuning {
    // Tuners go here
    // Website http://192.168.43.1:10158/
     @Tuner
    public static Procedure mecanumTuner() {
        return new MecanumTuner();
    }
}
