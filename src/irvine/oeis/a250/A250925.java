package irvine.oeis.a250;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250925 Number of (n+1) X (6+1) 0..2 arrays with no 2 X 2 subblock having its minimum diagonal element less than its minimum antidiagonal element.
 * @author Gregory Morse
 */
public class A250925 extends ArraySelector {

  /** Construct the sequence. */
  public A250925() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, DiagonalStatistic.MINIMUM, DiagonalStatistic.MINIMUM, true, true), 1, n -> new int[] {n + 1, 7});
  }
}
