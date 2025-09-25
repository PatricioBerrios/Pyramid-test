package com.ncr.test.pyramid.solver.impl;

import com.ncr.test.pyramid.data.Pyramid;
import com.ncr.test.pyramid.solver.PyramidSolver;

/**
 * TASK: This is your 3rd task.
 * Please implement the class to satisfy the interface. *
 */
public class YourSolver implements PyramidSolver {

    /* I used the previous algorithm as a base and added an aux array
   to avoid recalculating the same subproblems multiple times */

    @Override
    public long pyramidMaximumTotal(Pyramid pyramid) {

        int rows = pyramid.getRows();
        Long[][] aux = new Long[rows][rows];
        return getTotalAbove(rows - 1, 0, pyramid, aux);
    }

    private long getTotalAbove(int row, int col, Pyramid pyramid, Long[][] aux) {

        if (row == 0){
            return pyramid.get(0, col);
        }

        if (aux[row][col] != null){
            return aux[row][col];
        }

        int myValue = pyramid.get(row, col);

        long left  = myValue + getTotalAbove(row - 1, col, pyramid, aux);
        long right = myValue + getTotalAbove(row - 1, col + 1, pyramid, aux);

        aux[row][col] = Math.max(left, right);
        return aux[row][col];
    }
    
}
