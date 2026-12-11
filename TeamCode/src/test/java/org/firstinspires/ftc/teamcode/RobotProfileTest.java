package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
import org.junit.Test;
import static org.junit.Assert.assertTrue;

import java.io.File;

public class RobotProfileTest {
    @Test
    public void createProfile() {
        System.out.println("Hello Scratch\n");
        RobotProfile p = new RobotProfile();
        p.createSampleProfile();
        try {
            p.saveToFile(new java.io.File("/Users/haifeng/Desktop/test-profile.json"));
        }
        catch (Exception ex) {
            ex.printStackTrace();
        }
        assertTrue(true);
    }

    @Test
    public void readProfile() {
        System.out.println("Read profile test\n");
        try {
            RobotProfile p = RobotProfile.loadFromFile(new File("/Users/haifeng/Desktop/profileA.json"));
            System.out.println(p);
        }
        catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}