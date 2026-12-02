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

        //the CAN IDs for various devices
        public static final int kKrakenExampleCANID = 3;
        public static final int kKrakenFollowerExampleCANID = 4;
    
        //MY NEW CODE
        public static final int driverXboxControllerPort = 1;
        public static final int operatorXboxControllerPort = 1;
        public static final int maxMotorOutput = 1;
        public static final int leftLeaderCANID = 1; //TODO: get real CANID
        public static final int leftFollowerCANID = 1; //TODO: get real CANID
        public static final int rightLeaderCANID = 1; //TODO: get real CANID
        public static final int rightFollowerCANID =1; //TODO: get real CANID

        public static final int ElevatorCANID =1; //TODO: get real CANID
        public static final int ServoCANID =1; //TODO: get real CANID

         public static final double kExampleDouble = 1.0;
        public static final double kMotorSpeed = 0.1;
        public static double kMotorVelocityRPS = 1;
        public static final double kMotorPosition = 1;
        public static final double kMotorPosition2 = 5;
        public static final double kMotorVelocityRPS2 = .05;// (5/100). here, the 5 is the goal rps. Kraken x60 motors have a max speed of 100 rps
        //we put the goal rps over the max to tell the motor a percent power to run! you also need to account for gear ratios if applicable
        public static double k_exampleValueToBeTuned = 1;
    }


}