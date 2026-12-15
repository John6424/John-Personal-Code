// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import java.security.PrivateKey;

import javax.xml.crypto.KeySelector.Purpose;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.FeedbackSensorSourceValue;

import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ClimberSubsystem extends SubsystemBase {

  private TalonFX climberMotor = new TalonFX(15,"Upper Deck");
  private DigitalInput limit = new DigitalInput(0);
  private TalonFXConfiguration config = new TalonFXConfiguration();
  

  /** Creates a new ClimberSubsystem. */
  public ClimberSubsystem() {
    config.Feedback.FeedbackSensorSource = FeedbackSensorSourceValue.RotorSensor;
    config.Feedback.SensorToMechanismRatio = 5;
    
    climberMotor.getConfigurator().apply(config);

  }

  public void setClimberPower(double power){
    climberMotor.set(power);
  }

  public boolean isLimitHit(){
    return limit.get();
  }

  public double getMotorPosition(){
    return climberMotor.getPosition().getValueAsDouble();

  }

  @Override
  public void periodic(){
   System.out.println(getMotorPosition());


    // This method will be called once per scheduler run
  }
}
