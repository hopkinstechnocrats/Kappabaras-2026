package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class ElevatorSubsystem extends SubsystemBase {

     WPI_TalonSRX ElevatorMotor;

    public ElevatorSubsystem() {

        ElevatorMotor = new WPI_TalonSRX(Constants.SubsystemConstants.ElevatorCANID);

    }



    public void ElevatorMotorPercentSpeed (double speed){
        ElevatorMotor.set(speed);
    }
        


}
