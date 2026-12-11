package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251017 Number of (n+1)X(6+1) 0..2 arrays with no 2X2 subblock having the sum of its diagonal elements less than the maximum of its antidiagonal elements.
 * @author Gregory Morse
 */
public class A251017 extends ArraySelector {

  /** Construct the sequence. */
  public A251017() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, DiagonalStatistic.SUM, DiagonalStatistic.MAXIMUM, true, true), 1, n -> new int[] {n + 1, 7});
  }
}
