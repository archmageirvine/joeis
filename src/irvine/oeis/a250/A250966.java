package irvine.oeis.a250;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250966 Number of (n+1)X(n+1) 0..1 arrays with no 2X2 subblock having the sum of its diagonal elements less than the absolute difference of its antidiagonal elements.
 * @author Gregory Morse
 */
public class A250966 extends ArraySelector {

  /** Construct the sequence. */
  public A250966() {
    super(1, new BlockConstraintArray(1, 1, 1, 2, DiagonalStatistic.SUM, DiagonalStatistic.ABSOLUTE_DIFFERENCE, true, true), 1, n -> new int[] {n + 1, n + 1});
  }
}
