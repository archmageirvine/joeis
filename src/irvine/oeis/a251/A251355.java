package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251355 Number of (n+1)X(4+1) 0..3 arrays with no 2X2 subblock having its maximum diagonal element less than the absolute difference of its antidiagonal elements.
 * @author Gregory Morse
 */
public class A251355 extends ArraySelector {

  /** Construct the sequence. */
  public A251355() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, DiagonalStatistic.MAXIMUM, DiagonalStatistic.ABSOLUTE_DIFFERENCE, true, true), 1, n -> new int[] {n + 1, 5});
  }
}
