package com.cts.doingassignment.steps;

import com.cts.doingassignment.assignment.ProcessInstructions;

public abstract class Process implements ProcessInstructions {
    public void readInstructions(){
        System.out.println("Reading instructions carefully.");
    }
    public void checkDeadline(){
        System.out.println("Deadline checked and marked.");
    }
    public abstract void gatherInformation();
}
