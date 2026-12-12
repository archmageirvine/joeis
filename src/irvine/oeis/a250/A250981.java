package irvine.oeis.a250;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250981 Number of (n+1) X (7+1) 0..2 arrays with no 2 X 2 subblock having the sum of its diagonal elements less than the absolute difference of its antidiagonal elements.
 * @author Gregory Morse
 */
public class A250981 extends ArraySelector {

  /** Construct the sequence. */
  public A250981() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, DiagonalStatistic.SUM, DiagonalStatistic.ABSOLUTE_DIFFERENCE, true, true), 1, n -> new int[] {n + 1, 8});
  }
}
