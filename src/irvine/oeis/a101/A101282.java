package irvine.oeis.a101;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A101282 Triangle read by rows: T(n,k) is the number of Schroeder paths of length 2n and having k valleys.
 * @author Gregory Morse
 */
public class A101282 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A101282() {
    super(1, Mode.SCHROEDER, Statistic.VALLEY, 1, 0, n -> n - 1);
  }
}
