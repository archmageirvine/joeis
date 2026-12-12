package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251093 Number of (n+1)X(n+1) 0..1 arrays with no 2X2 subblock having its minimum diagonal element less than its minimum antidiagonal element.
 * @author Gregory Morse
 */
public class A251093 extends ArraySelector {

  /** Construct the sequence. */
  public A251093() {
    super(1, new BlockConstraintArray(1, 1, 1, 2, DiagonalStatistic.MINIMUM, DiagonalStatistic.MINIMUM, true, true), 1, n -> new int[] {n + 1, n + 1});
  }
}
