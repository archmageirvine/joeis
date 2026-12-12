package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251008 Number of (n+1) X (6+1) 0..2 arrays with no 2 X 2 subblock having its maximum diagonal element less than the absolute difference of its antidiagonal elements.
 * @author Gregory Morse
 */
public class A251008 extends ArraySelector {

  /** Construct the sequence. */
  public A251008() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, DiagonalStatistic.MAXIMUM, DiagonalStatistic.ABSOLUTE_DIFFERENCE, true, true), 1, n -> new int[] {n + 1, 7});
  }
}
