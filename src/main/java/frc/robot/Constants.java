package frc.robot;

public final class Constants{

    //in this file, youll notice that all of the variable names start with a k
    //it specifies it as a constant value so other programmers can better understand what the constant is quicker
    public static final class SensorConstants{
        public static final int kPhotoSensorPort = 1; //should be set to the number of the DIO port the sensor is connected to
        public static final int kLimitSwitchPort = 1; //should be set to the analog input port on the roboRIO
    }

    public static final class SubsystemConstants{
        public static final int kOperatorControllerPort = 1;//the port in the driver station for the operator controller

      
    
        //MY NEW CODE
        public static final int driverXboxControllerPort = 0;
        public static final int operatorXboxControllerPort = 1;
        public static final double maxMotorOutput = .3;
        public static final double maxMotorOutputTurbo = .6;
        public static final int leftLeaderCANID = 11; //TODO: get real CANID
        public static final int leftFollowerCANID = 4; //TODO: get real CANID
        public static final int rightLeaderCANID = 7; //TODO: get real CANID
        public static final int rightFollowerCANID =4; //TODO: get real CANID

        public static final int ElevatorCANID =3; //TODO: get real CANID
        public static final int ForkliftCANID =6; //TODO: get real CANID
        public static final double ElevatorPower =.6;
        public static final double ForkliftPower =.2;
        public static final double BreakSpeed =0;

    }

}