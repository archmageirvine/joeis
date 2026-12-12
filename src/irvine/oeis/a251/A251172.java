package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251172 Number of (n+1)X(5+1) 0..3 arrays with no 2X2 subblock having the minimum of its diagonal elements less than the absolute difference of its antidiagonal elements.
 * @author Gregory Morse
 */
public class A251172 extends ArraySelector {

  /** Construct the sequence. */
  public A251172() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, DiagonalStatistic.MINIMUM, DiagonalStatistic.ABSOLUTE_DIFFERENCE, true, true), 1, n -> new int[] {n + 1, 6});
  }
}
