package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251166 Number of (n+1)X(7+1) 0..3 arrays with no 2X2 subblock having the maximum of its diagonal elements greater than the absolute difference of its antidiagonal elements.
 * @author Gregory Morse
 */
public class A251166 extends ArraySelector {

  /** Construct the sequence. */
  public A251166() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, DiagonalStatistic.MAXIMUM, DiagonalStatistic.ABSOLUTE_DIFFERENCE, false, true), 1, n -> new int[] {n + 1, 8});
  }
}
