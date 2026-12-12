package irvine.oeis.a250;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;

/**
 * A250982 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with no 2X2 subblock having the sum of its diagonal elements less than the absolute difference of its antidiagonal elements.
 * @author Gregory Morse
 */
public class A250982 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A250982() {
    super(1, 2, 2, 3, DiagonalStatistic.SUM, DiagonalStatistic.ABSOLUTE_DIFFERENCE, true, true);
  }
}
