package com.cts.doingassignment.implementation;
import com.cts.doingassignment.steps.Process;
import com.cts.doingassignment.steps.Guidelines;
public class StudentAssignment extends Process{

    public void gatherInformation(){
        System.out.println("Gathering data from books and websites.");
    }
    public void writeContent(){
        System.out.println("Writing the content.");
    }
    public void reviewWork(){
        System.out.println("Reviewing the content.");
    }
    public void workSubmission(){
        System.out.println("Submitting the assignment.");
    }
}
