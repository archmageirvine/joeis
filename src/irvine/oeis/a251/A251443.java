package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251443 Number of (n+1)X(n+1) 0..2 arrays with no 2X2 subblock having the minimum of its diagonal elements less than the absolute difference of its antidiagonal elements.
 * @author Gregory Morse
 */
public class A251443 extends ArraySelector {

  /** Construct the sequence. */
  public A251443() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, DiagonalStatistic.MINIMUM, DiagonalStatistic.ABSOLUTE_DIFFERENCE, true, true), 1, n -> new int[] {n + 1, n + 1});
  }
}
