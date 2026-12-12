package irvine.oeis.a250;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;

/**
 * A250913 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with no 2X2 subblock having its maximum diagonal element less than its minimum antidiagonal element.
 * @author Gregory Morse
 */
public class A250913 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A250913() {
    super(1, 2, 2, 3, DiagonalStatistic.MAXIMUM, DiagonalStatistic.MINIMUM, true, true);
  }
}
