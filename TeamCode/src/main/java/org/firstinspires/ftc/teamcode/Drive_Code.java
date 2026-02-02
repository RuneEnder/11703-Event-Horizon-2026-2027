package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

/**
 * Awesome cool comments here
 * <p>
 * Such very cool comments. click the little edit button to the top left of this
 * to find out what the potatoes is going on.
 * <p>
 * POTATO
 */


@TeleOp(name = "Drive Code", group = "Linear OpMode")
@Config
public class Drive_Code extends LinearOpMode {

    // Any variables up here appear in dashboard:
    public static int exampleDashboardVar = 2;
    public static float stopperMax = 0.05F;
    public static float stopperMin = 0;
    public static float outtakeTargetSpeed = 2450;



    @Override
    public void runOpMode() throws InterruptedException {
        // Initialization ↓


        // Setup telemetry
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        MecanumDrive drive = new MecanumDrive(hardwareMap);

        StateMachine stateMachine = new StateMachine(hardwareMap);
        IOManager ioManager  = stateMachine.getIoManager();



        // Initialization ↑ and Start ↓
        // waitForStart();
        while (!opModeIsActive()) {
            stateMachine.runStateInit(gamepad1.rightBumperWasPressed(), gamepad1.bWasPressed(), gamepad1.aWasPressed());
            telemetry.addData("Location: ", (stateMachine.isRedAlliance ? "Red " : "Blue ") + (stateMachine.isWallSide ? "Wall" : "Goal"));
            telemetry.addData("StartPose: ", stateMachine.startPose);
            telemetry.update();
        }



        // Start ↑ and Primary Loop ↓
        while (opModeIsActive() && !isStopRequested()) {

            boolean toggleIntakeButton = gamepad1.rightBumperWasPressed(); // This one specifically MUST be rising edge / include "wasPressed()"
            boolean ShooterButton = gamepad1.aWasPressed() || gamepad1.aWasReleased();
            float rotatinatorSpeed =  gamepad1.right_trigger - gamepad1.left_trigger;

            // Run functions
            drive.runDriveCode(
                    gamepad1.left_stick_x,
                    gamepad1.left_stick_y,
                    gamepad1.right_stick_x);


            stateMachine.runFunctions(toggleIntakeButton, ShooterButton, stopperMax,stopperMin, rotatinatorSpeed, outtakeTargetSpeed);



            telemetry.addData("Example : ", 2);
            telemetry.update();

        }

        // Primary Loop ↑ and Post Tele-op ↓


        // Stops motors after op mode is no longer active
        drive.rightBack.setPower(0);
        drive.rightFront.setPower(0);
        drive.leftFront.setPower(0);
        drive.leftBack.setPower(0);





        ioManager.intakeMotor.setPower(0);
        ioManager.outtakeMotor.setPower(0);

    } // End of Drive_Code class




}


