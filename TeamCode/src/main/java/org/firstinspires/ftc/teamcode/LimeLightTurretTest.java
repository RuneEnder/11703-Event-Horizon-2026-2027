package org.firstinspires.ftc.teamcode;

import static java.lang.Math.abs;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

//Motor + servo Imports
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.sun.tools.javac.util.BasicDiagnosticFormatter;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.LLStatus;
import com.qualcomm.hardware.limelightvision.Limelight3A;

//http://limelight-potato.local:5801

@TeleOp(name = "LimeLightTurretTest", group = "Linear OpMode")
@Config
public class LimeLightTurretTest extends LinearOpMode {
    Limelight3A slimelight;
    public void runOpMode() throws InterruptedException {
        slimelight = hardwareMap.get(Limelight3A.class, "slimelight");
        slimelight.setPollRateHz(100); // This sets how often we ask Slimelight for data (100 times per second)
        slimelight.start(); // This tells Limelight to start looking!
        slimelight.pipelineSwitch(0); // Switch to pipeline number 0

        waitForStart();

        while (opModeIsActive() && !isStopRequested()) { // LOOPotato
            LLResult result = slimelight.getLatestResult();
            if (result != null && result.isValid()) {
                double tx = result.getTx(); // How far left or right the target is (degrees)
                double ty = result.getTy(); // How far up or down the target is (degrees)
                double ta = result.getTa(); // How big the target looks (0%-100% of the image)

                telemetry.addData("Target X", tx);
                telemetry.addData("Target Y", ty);
                telemetry.addData("Target Area", ta);
            } else {
                telemetry.addData("Limelight", "No Targets");
            }
        }
    }
}
