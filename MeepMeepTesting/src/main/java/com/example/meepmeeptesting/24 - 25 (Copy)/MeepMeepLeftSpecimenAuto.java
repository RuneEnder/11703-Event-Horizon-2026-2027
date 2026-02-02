//package com.example.meepmeeptesting;
//
//import com.acmerobotics.roadrunner.geometry.Pose2d;
//import com.acmerobotics.roadrunner.geometry.Vector2d;
//
//import org.rowlandhall.meepmeep.MeepMeep;
//import org.rowlandhall.meepmeep.roadrunner.DefaultBotBuilder;
//import org.rowlandhall.meepmeep.roadrunner.entity.RoadRunnerBotEntity;
//
//import java.util.Vector;
//
//public class MeepMeepLeftSpecimenAuto {
//
//    public static Vector2d hangingPos = new Vector2d(0, -33);
//    public static Pose2d scorePos = new Pose2d(-53, -53, Math.toRadians(45));
//    public static Pose2d sample1Pos = new Pose2d(-47, -38, Math.toRadians(90));
//    public static Pose2d sample2Pos = new Pose2d(-58, -38, Math.toRadians(90));
//    public static Pose2d sample3Pos = new Pose2d(-56, -24, Math.toRadians(180));
//
//
//    public static Pose2d sample1PosColor = new Pose2d(36, -24, 0);
//    public static Pose2d sample2PosColor = new Pose2d(47, -24, 0);
//    public static Pose2d sample3PosColor = new Pose2d(56, -24, 0);
//    public static Pose2d midPointColor = new Pose2d(0,-37, Math.toRadians(0));
//
//
//
//    public static void main(String[] args) {
//        // Declare a MeepMeep instance
//        // With a field size of 800 pixels
//        MeepMeep meepMeep = new MeepMeep(600);
//
//        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep).setDimensions(16.25, 18)
//                // Required: Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
//                .setConstraints(60, 60, Math.toRadians(180), Math.toRadians(180), 15)
//                // Option: Set theme. Default = ColorSchemeRedDark()
//                .followTrajectorySequence(drive ->
//                                drive.trajectorySequenceBuilder(new Pose2d(14, -63.5, Math.toRadians(180)))
//////                                Use this if we're hanging
//////                                .splineToConstantHeading(hangingPos, Math.toRadians(90))
////                                .lineToLinearHeading(scorePos)
//////                                Use this if we're hanging
//////                                .lineToConstantHeading(backAwayPos1)
//
////                                        .lineToLinearHeading(new Pose2d(-1, -35, Math.toRadians(180)))
//                                        .lineToLinearHeading(new Pose2d(-1, -41, Math.toRadians(180)))
//                                        .lineToLinearHeading(new Pose2d(14, -48, Math.toRadians(-45)))
//
//                                        .setTangent(Math.toRadians(0))
//                                        .splineToConstantHeading(new Vector2d(33, -40), Math.toRadians(0))
//                                        .splineToConstantHeading(new Vector2d(37, -16), Math.toRadians(-20))
//
//                                        .splineToConstantHeading(new Vector2d(39, -65), Math.toRadians(180))
//                                        .splineToConstantHeading(new Vector2d(39, -40), Math.toRadians(90))
//                                        .splineToConstantHeading(new Vector2d(44, -16), Math.toRadians(-20))
//
//                                        .splineToConstantHeading(new Vector2d(45, -65), Math.toRadians(180))
//                                        .splineToConstantHeading(new Vector2d(43, -40), Math.toRadians(90))
////
//                                        .setTangent(Math.toRadians(90))
//                                        .splineToLinearHeading(new Pose2d(49, -15, Math.toRadians(0)), Math.toRadians(0))
//                                        .setTangent(180)
//
//                                        .splineToConstantHeading(new Vector2d(55,-65), Math.toRadians(180))
//
//                                        .splineToLinearHeading(new Pose2d(29, -48, Math.toRadians(-5)), Math.toRadians(-90))
//                                        .setTangent(-90)
//                                        .splineToLinearHeading(new Pose2d(29, -65, Math.toRadians(-5)), Math.toRadians(-90))
//                                        .setTangent(Math.toRadians(90))
//                                        .splineToLinearHeading(new Pose2d(26, -48, Math.toRadians(0)), Math.toRadians(180))
//                                        .setTangent(180)
//                                        .splineToLinearHeading(new Pose2d(2, -37, Math.toRadians(182)), Math.toRadians(90))
//                                        .setTangent(90)
//                                        .splineToConstantHeading(new Vector2d(2, -34.75), 90)
//                                        .setTangent(-90)
//
//                                        .splineToLinearHeading(new Pose2d(29, -48, Math.toRadians(-5)), Math.toRadians(-90))
//                                        .setTangent(-90)
//                                        .splineToLinearHeading(new Pose2d(29, -65, Math.toRadians(-5)), Math.toRadians(-90))
//                                        .setTangent(Math.toRadians(90))
//                                        .splineToLinearHeading(new Pose2d(26, -48, Math.toRadians(0)), Math.toRadians(180))
//                                        .setTangent(180)
//                                        .splineToLinearHeading(new Pose2d(2, -37, Math.toRadians(182)), Math.toRadians(90))
//                                        .setTangent(90)
//                                        .splineToConstantHeading(new Vector2d(2, -34.75), 90)
//                                        .setTangent(-90)
//
//                                        .splineToLinearHeading(new Pose2d(29, -48, Math.toRadians(-5)), Math.toRadians(-90))
//                                        .setTangent(-90)
//                                        .splineToLinearHeading(new Pose2d(29, -65, Math.toRadians(-5)), Math.toRadians(-90))
//                                        .setTangent(Math.toRadians(90))
//                                        .splineToLinearHeading(new Pose2d(26, -48, Math.toRadians(0)), Math.toRadians(180))
//                                        .setTangent(180)
//                                        .splineToLinearHeading(new Pose2d(2, -37, Math.toRadians(182)), Math.toRadians(90))
//                                        .setTangent(90)
//                                        .splineToConstantHeading(new Vector2d(2, -34.75), 90)
//                                        .setTangent(-90)
//
//                                        .splineToLinearHeading(new Pose2d(29, -48, Math.toRadians(-5)), Math.toRadians(-90))
//                                        .setTangent(-90)
//                                        .splineToLinearHeading(new Pose2d(29, -65, Math.toRadians(-5)), Math.toRadians(-90))
//                                        .setTangent(Math.toRadians(90))
//                                        .splineToLinearHeading(new Pose2d(26, -48, Math.toRadians(0)), Math.toRadians(180))
//                                        .setTangent(180)
//                                        .splineToLinearHeading(new Pose2d(2, -37, Math.toRadians(182)), Math.toRadians(90))
//                                        .setTangent(90)
//                                        .splineToConstantHeading(new Vector2d(2, -34.75), 90)
//                                        .setTangent(0)
//
//                                        .splineToConstantHeading(new Vector2d(40,-30), Math.toRadians(90))
//                                        .splineToConstantHeading(new Vector2d(35,-15), Math.toRadians(180))
//                                        .splineToConstantHeading(new Vector2d(25,-15), Math.toRadians(180))
//                                        .build()
//                );
//
//        meepMeep.setBackground(MeepMeep.Background.FIELD_INTOTHEDEEP_JUICE_DARK)
//                .setDarkMode(true)
//                .setBackgroundAlpha(0.95f)
//                .addEntity(myBot)
//                .start();
//    }
//}