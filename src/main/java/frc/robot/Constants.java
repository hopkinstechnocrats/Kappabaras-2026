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
        public static final int driverXboxControllerPort = 1;
        public static final int operatorXboxControllerPort = 1;
        public static final double maxMotorOutput = .3;
        public static final int leftLeaderCANID = 1; //TODO: get real CANID
        public static final int leftFollowerCANID = 1; //TODO: get real CANID
        public static final int rightLeaderCANID = 1; //TODO: get real CANID
        public static final int rightFollowerCANID =1; //TODO: get real CANID

        public static final int ElevatorCANID =1; //TODO: get real CANID
        public static final int ForkliftCANID =1; //TODO: get real CANID
        public static final double ElevatorPower =.1;
        public static final double ForkliftPower =.1;
        public static final double BreakSpeed =0;
        public static final double maxMotorOutputTurbo =.6;

    }

}