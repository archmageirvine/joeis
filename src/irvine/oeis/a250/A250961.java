package irvine.oeis.a250;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250961 Number of (n+1)X(4+1) 0..3 arrays with no 2X2 subblock having its minimum diagonal element less than its minimum antidiagonal element.
 * @author Gregory Morse
 */
public class A250961 extends ArraySelector {

  /** Construct the sequence. */
  public A250961() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, DiagonalStatistic.MINIMUM, DiagonalStatistic.MINIMUM, true, true), 1, n -> new int[] {n + 1, 5});
  }
}
