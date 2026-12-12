package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;

/**
 * A251359 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with no 2X2 subblock having its maximum diagonal element less than the absolute difference of its antidiagonal elements.
 * @author Gregory Morse
 */
public class A251359 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A251359() {
    super(1, 2, 2, 4, DiagonalStatistic.MAXIMUM, DiagonalStatistic.ABSOLUTE_DIFFERENCE, true, true);
  }
}
