package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251280 Number of (n+1)X(5+1) 0..3 arrays with no 2X2 subblock having its maximum diagonal element less than its minimum antidiagonal element.
 * @author Gregory Morse
 */
public class A251280 extends ArraySelector {

  /** Construct the sequence. */
  public A251280() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, DiagonalStatistic.MAXIMUM, DiagonalStatistic.MINIMUM, true, true), 1, n -> new int[] {n + 1, 6});
  }
}
