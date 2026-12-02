package frc.robot;
import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;


import com.ctre.phoenix6.configs.TalonFXConfiguration;

public class constants {
    public class intakeConstants {
        public static final int intakeExtenedMotor = 3;
        public static final int intakeRunMotor = 4;
        public static final int xboxController = 2;
        public static final int intakeEncoderChannelA = 0;
        public static final int intakeEncoderChannelB = 1;
        public static final double intakeExtened = 0.5;
        public static final double intakeRetractVoltage = -0.5;
        public static final double intakeRun = 0.8;
        public static final double intakeMaxOut = 100.0;
        public static final double intakeMaxIn = 0.0;

        // intake fisical constants

        public static final double intakeMass = 6.0; //kg
        public static final double gearRatio = 12.0; // 12:1
        public static final double distenceFromCenterMass = 0.60; //m
        public static final double krakenStallTorqueNM = 7.09;
        public static final double intakeLiftVoltes = ((intakeMass * 9.81 * distenceFromCenterMass) / gearRatio)
        / krakenStallTorqueNM * 12.0;

        public static final double intakekP = 0.11;
        public static final double intakekI = 0.5;
        public static final double intakekD = 0.001;
        public static final double intakekV = 0.12;

        public static final Slot0Configs intrinscsD = new Slot0Configs().withKP(intakekP).withKI(intakekI).withKD(intakekD);
    }
}
