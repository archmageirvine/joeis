package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;

/**
 * A251175 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with no 2X2 subblock having the minimum of its diagonal elements less than the absolute difference of its antidiagonal elements.
 * @author Gregory Morse
 */
public class A251175 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A251175() {
    super(1, 2, 2, 4, DiagonalStatistic.MINIMUM, DiagonalStatistic.ABSOLUTE_DIFFERENCE, true, true);
  }
}
