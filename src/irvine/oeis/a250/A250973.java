package irvine.oeis.a250;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;

/**
 * A250973 T(n,k)=Number of (n+1)X(k+1) 0..1 arrays with no 2X2 subblock having the sum of its diagonal elements less than the absolute difference of its antidiagonal elements.
 * @author Gregory Morse
 */
public class A250973 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A250973() {
    super(1, 2, 2, 2, DiagonalStatistic.SUM, DiagonalStatistic.ABSOLUTE_DIFFERENCE, true, true);
  }
}
