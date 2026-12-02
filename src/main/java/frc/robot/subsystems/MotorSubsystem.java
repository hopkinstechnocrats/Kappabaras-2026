package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class MotorSubsystem extends SubsystemBase{
    
    WPI_TalonSRX mechanismOne;

    WPI_TalonSRX mechanismTwo;


    public MotorSubsystem(){
        mechanismOne = new WPI_TalonSRX(Constants.testMotorCANID);
        mechanismTwo = new WPI_TalonSRX(Constants.mechanismtwoCANID);
    }

    public void mechanismOneSpin(double power){
        mechanismOne.set(power);
    }

    public void mechanismTwoSpin(double power){
        mechanismTwo.set(power);
    }

    public void brake(){
        mechanismOne.set(Constants.testMotorBrakeSpeed);
        mechanismTwo.set(Constants.testMotorBrakeSpeed);
    }
}