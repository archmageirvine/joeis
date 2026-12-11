package irvine.oeis.a101;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A101895 Triangle read by rows: T(n,k) is the number of Schroeder paths of length 2n and having k peaks at even height.
 * @author Gregory Morse
 */
public class A101895 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A101895() {
    super(1, Mode.SCHROEDER, Statistic.EVEN_PEAK, 1, 0, n -> n - 1);
  }
}
