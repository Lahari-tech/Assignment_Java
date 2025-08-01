package com.cts.doingassignment.userInterface;

import com.cts.doingassignment.implementation.StudentAssignment;
import com.cts.doingassignment.implementation.GuidelineCheck;

public class Driver {
    public static void main(String args[]){
        StudentAssignment sa=new StudentAssignment();
        sa.readInstructions();
        sa.checkDeadline();
        sa.gatherInformation();
        sa.writeContent();
        sa.reviewWork();
        sa.workSubmission();

        GuidelineCheck gc=new GuidelineCheck();
        gc.followFormatting();
        gc.checkPlagiarism();
        switch(Process ps):
            case
    }
}
