package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;

/**
 * A251491 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with no 2X2 subblock having the sum of its diagonal elements less than the minimum of its antidiagonal elements.
 * @author Gregory Morse
 */
public class A251491 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A251491() {
    super(1, 2, 2, 4, DiagonalStatistic.SUM, DiagonalStatistic.MINIMUM, true, true);
  }
}
