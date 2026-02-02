//package com.example.meepmeeptesting;
//
//import com.acmerobotics.roadrunner.geometry.Pose2d;
//import com.acmerobotics.roadrunner.geometry.Vector2d;
//
//import org.rowlandhall.meepmeep.MeepMeep;
//import org.rowlandhall.meepmeep.roadrunner.DefaultBotBuilder;
//import org.rowlandhall.meepmeep.roadrunner.entity.RoadRunnerBotEntity;
//
//public class MeepMeepLeft {
//
//    public static int scoreHeight=4;
//    public static Vector2d hangingPos = new Vector2d(0, -33);
//    public static Vector2d scoreVec = new Vector2d(-55, -54.5); //45
//    public static Pose2d scorePos = new Pose2d(-53, -53, Math.toRadians(45)); //45
//    public static Vector2d sample1Pos = new Vector2d(-50, -51); //90
//    public static Vector2d sample2Pos = new Vector2d(-61.25, -51.5);//90
//    public static Vector2d sample3Pos = new Vector2d(-61.5, -49);//90
//
//    public static Pose2d sample1PosColor = new Pose2d(36, -24, 0); //0
//    public static Pose2d sample2PosColor = new Pose2d(47, -24, 0);//0
//    public static Pose2d sample3PosColor = new Pose2d(58, -24, 0);//0
//    public static Pose2d midPointColor = new Pose2d(0, -37, Math.toRadians(0));
//    public static Pose2d startingPos;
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
//                        drive.trajectorySequenceBuilder(new Pose2d(-15, -63.5,0))
//                                .lineToLinearHeading(new Pose2d(-56.5, -55.5, Math.toRadians(45)))
//                                .lineToLinearHeading(new Pose2d(-45, -53.5, Math.toRadians(90)))
//                                .lineToLinearHeading(new Pose2d(sample1Pos, Math.toRadians(90)))
//                                .lineToLinearHeading(new Pose2d(scoreVec, Math.toRadians(45)))
//                                .lineToLinearHeading(new Pose2d(sample2Pos, Math.toRadians(95)))
//                                .lineToLinearHeading(new Pose2d(scoreVec, Math.toRadians(45)))
//                                .lineToLinearHeading(new Pose2d(sample1Pos, Math.toRadians(90)))
//                                .lineToLinearHeading(new Pose2d(sample3Pos, Math.toRadians(115)))
//                                .lineToLinearHeading(new Pose2d(-55, -54.5, Math.toRadians(45)))
//                                .setTangent(90)
//                                .splineToLinearHeading(new Pose2d(-40,-20, 0), Math.toRadians(0))
//                                .setTangent(0)
//                                .splineToConstantHeading(new Vector2d(-30, -20), 0)
//                                .build()
//                );
//
//        meepMeep.setBackground(MeepMeep.Background.FIELD_INTOTHEDEEP_JUICE_DARK)
//                .setDarkMode(true)
//                .setBackgroundAlpha(0.95f)
//                .addEntity(myBot)
//                .start();
//    }
//}