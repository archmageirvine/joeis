package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;

/**
 * A251402 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with no 2X2 subblock having the sum of its diagonal elements less than the absolute difference of its antidiagonal elements.
 * @author Gregory Morse
 */
public class A251402 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A251402() {
    super(1, 2, 2, 4, DiagonalStatistic.SUM, DiagonalStatistic.ABSOLUTE_DIFFERENCE, true, true);
  }
}
