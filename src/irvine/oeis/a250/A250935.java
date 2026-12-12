package irvine.oeis.a250;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;

/**
 * A250935 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with no 2X2 subblock having a diagonal absolute difference less than its antidiagonal absolute difference.
 * @author Gregory Morse
 */
public class A250935 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A250935() {
    super(1, 2, 2, 4, DiagonalStatistic.ABSOLUTE_DIFFERENCE, DiagonalStatistic.ABSOLUTE_DIFFERENCE, true, true);
  }
}
