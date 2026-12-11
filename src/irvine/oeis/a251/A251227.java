package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251227 Number of (n+1)X(7+1) 0..1 arrays with no 2X2 subblock having the minimum of its diagonal elements greater than the absolute difference of its antidiagonal elements.
 * @author Gregory Morse
 */
public class A251227 extends ArraySelector {

  /** Construct the sequence. */
  public A251227() {
    super(1, new BlockConstraintArray(1, 1, 1, 2, DiagonalStatistic.MINIMUM, DiagonalStatistic.ABSOLUTE_DIFFERENCE, false, true), 1, n -> new int[] {n + 1, 8});
  }
}
