package irvine.oeis.a250;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250833 Number of (n+1) X (n+1) 0..2 arrays with no 2 X 2 subblock having a diagonal absolute difference less than its antidiagonal absolute difference.
 * @author Gregory Morse
 */
public class A250833 extends ArraySelector {

  /** Construct the sequence. */
  public A250833() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, DiagonalStatistic.ABSOLUTE_DIFFERENCE, DiagonalStatistic.ABSOLUTE_DIFFERENCE, true, true), 1, n -> new int[] {n + 1, n + 1});
  }
}
