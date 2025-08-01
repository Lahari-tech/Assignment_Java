package com.cts.doingassignment.steps;

import com.cts.doingassignment.assignment.ExtraGuidelines;

public abstract class Guidelines implements ExtraGuidelines {
    public void followFormatting(){
        System.out.println("Following formatting rules.");
    }
    public abstract void checkPlagiarism();
}
