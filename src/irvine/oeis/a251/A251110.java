package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251110 Number of (n+1)X(5+1) 0..2 arrays with no 2X2 subblock having the maximum of its diagonal elements greater than the absolute difference of its antidiagonal elements.
 * @author Gregory Morse
 */
public class A251110 extends ArraySelector {

  /** Construct the sequence. */
  public A251110() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, DiagonalStatistic.MAXIMUM, DiagonalStatistic.ABSOLUTE_DIFFERENCE, false, true), 1, n -> new int[] {n + 1, 6});
  }
}
