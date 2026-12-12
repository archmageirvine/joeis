package irvine.oeis.a250;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250924 Number of (n+1)X(5+1) 0..2 arrays with no 2X2 subblock having its minimum diagonal element less than its minimum antidiagonal element.
 * @author Gregory Morse
 */
public class A250924 extends ArraySelector {

  /** Construct the sequence. */
  public A250924() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, DiagonalStatistic.MINIMUM, DiagonalStatistic.MINIMUM, true, true), 1, n -> new int[] {n + 1, 6});
  }
}
