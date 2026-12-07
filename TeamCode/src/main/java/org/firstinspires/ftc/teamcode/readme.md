## Readme

Welcome!

This is the Readme, in which there are hardware configurations as well as the instructions for how
to name and code properly. Please read everything carefully!

## Instructions
The Readme is a list of all the configurations and the guidelines of how to manage and code
everything. To code with hardware specifications, please ONLY refer to this sheet, as it will be 
the only one that will be constantly updated. This page is for use for both TeleOp and Auto. No one
shall touch this file except for Quan, S-hub, and Huy

## Naming
    Each file starts with version 0.1. For each new change, please resave the file
    and add 0.1 to the file name. For example, if you had shooter_0_3_11_26_Cherry, rename the 
    file like shooter_0_4_11_27_Cherry, with the date being whatever the day it was when you 
    modified the code. Every time we hit a version# such as 1.0 or 2.0, we will check through 
    all the code and see the progress that we have made so far. Every time we do this, we add 
    0.1 to the whole TeleOp or Autonomous version. In addition, it is possible to have
    duplicate files for the same piece of code. In this case, we will call a meeting and discuss
    on how to merge the two files. Please make sure to also add whether it is development or 
    production, and autonomous or teleop (robot centric/field centric). In this case _ means . or /
    ## MUST READ
        For naming your file, please follow this format:
        nameoffile_version_#_date_yourname_production or development.java
        Example:
        Shooter_0_1_11_26_Cherry_development.java, where Shooter is the name of the file,
        0_1 is the version number, 11_26 is the date,_production is current
        status of code, and _Cherry is the name.


## Spec Sheet-Configuration(Control Hub)
//Front end of robot is the intake
Motor Port 0-Front Left Motor; frontLeft
Motor Port 1-Front Right Motor; frontRight
Motor Port 2- Back Left Motor; backLeft
Motor Port 3-Back Right Motor; backRight

## Spec Sheet-Configuration(Expansion Hub)
Motor Port 0-Intake
Motor Port 1-Shooter

## File management
The repository is set up as such that there is a production(completed/tested) version and a 
development(nontested/in progress) version. There will be an autonomous and Teleop folder for 
each of them, please make sure that you put them in the correct spots.
For TeleOp specifically, there will be a FieldCentric and RobotCentric
Folder, which must also be followed through with. All of these folders are located in
master folder "Java", not java generated. Then, go to org.firstinspires.ftc.teamcode

## Development -> Production Checklist
This is the checklist that MUST be followed in order for a piece of code to be transitioned from 
Development to Production...

__ Is the code working with the robot? 
__Has it been extensively tested and CONFIRMED with the hardware team to be working?
__Has the hardware team given YOU the say-so that the code looks good?
__Have you checked with software lead about the code's overall structure/format?
__Has the file been named correctly?
__Has the driver been happy with the performance of the code? Have they requested anything to be 
added/removed?
__Have you commented on the file about what the code does, and what YOU have done to make it
work?
__Have you sent a video to the of the robot with your code to the coach to prove that it is working?

If the code passes all of these requirements, you may put it in the CORRECT folder in the Production

## Version updates
When updating a production/developement version, be sure to tell ALL team members and coaches about
the update to avoid confusion. Also, commit the code to development before you stop and leave.
## Cherry
You better follow these rules or WE will jump your new house and send you to under the bridge.
## Pushing vs Commit
Commit only saves the code that you have written to your own computer's storage, while
pushing saves all of that code to a remote server like GitHub or GitLab for everyone to see.
The shortcut for this on your WINDOWS computer is: Ctrl + K for commit, and Ctrl + Shift + K
for push.