package com.ncr.test.pyramid.solver.impl;

import com.ncr.test.pyramid.data.Pyramid;
import com.ncr.test.pyramid.solver.PyramidSolver;

/**
 * TASK: There is something wrong here. A few things actually... 
 */
public class NaivePyramidSolver implements PyramidSolver {

    /*The simple recursive solution ends up recalculating the same cells over and over
    since many paths share the same sub-cells
    This makes it really slow for big pyramids*/

    @Override
    public long pyramidMaximumTotal(Pyramid pyramid) {
        return getTotalAbove(pyramid.getRows() - 1, 0, pyramid);
    }

    private long getTotalAbove(int row, int column, Pyramid pyramid) {

        /*This base case for the recursive function is not good
        * because it always returns 0 instead of the value
        * at the top of the pyramid, the solution it should
        * return the value at the top of pyramid: pyramid.get(0, column)*/
        if (row == 0) return 0;

        int myValue = pyramid.get(row, column);
        long left  = myValue + getTotalAbove(row - 1, column, pyramid);
        long right = myValue + getTotalAbove(row - 1, column + 1, pyramid);
        return Math.max(left, right);
    }
}