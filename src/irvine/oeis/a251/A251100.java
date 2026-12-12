package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;

/**
 * A251100 T(n,k)=Number of (n+1)X(k+1) 0..1 arrays with no 2X2 subblock having its minimum diagonal element less than its minimum antidiagonal element.
 * @author Gregory Morse
 */
public class A251100 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A251100() {
    super(1, 2, 2, 2, DiagonalStatistic.MINIMUM, DiagonalStatistic.MINIMUM, true, true);
  }
}
