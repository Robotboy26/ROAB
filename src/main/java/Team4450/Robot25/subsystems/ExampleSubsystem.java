// Copyright (c) FIRST and other WPILib contributors.
// Copyright (c) Olympia Robotics Federation 4450
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package Team4450.Robot25.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import Team4450.Lib.Util;

public class ExampleSubsystem extends SubsystemBase {
      private SparkFlex exampleMotor = new SparkFlex(2, MotorType.kBrushless);
      private SparkFlexConfig exampleMotorConfig = new SparkFlexConfig();

      private double voltage = 0;

  public ExampleSubsystem() {
      // Init example Subsystem
      exampleMotor.configure(exampleMotorConfig, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);
  }

  // Called on every Scheduler loop.
  @Override
  public void periodic() {
      // This runs ever like 0.02 seconds or something
      // voltage = exampleMotor.getBusVoltage();
      // Util.consoleLog(String.valueOf(voltage));
  }

  public void getVoltage() {
      // This runs ever like 0.02 seconds or something
      voltage = exampleMotor.getBusVoltage();
      Util.consoleLog(String.valueOf(voltage));
  }
}
