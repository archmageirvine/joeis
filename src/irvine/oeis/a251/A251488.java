package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251488 Number of (n+1)X(5+1) 0..3 arrays with no 2X2 subblock having the sum of its diagonal elements less than the minimum of its antidiagonal elements.
 * @author Gregory Morse
 */
public class A251488 extends ArraySelector {

  /** Construct the sequence. */
  public A251488() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, DiagonalStatistic.SUM, DiagonalStatistic.MINIMUM, true, true), 1, n -> new int[] {n + 1, 6});
  }
}
