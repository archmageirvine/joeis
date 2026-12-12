package irvine.oeis.a101;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A101275 Triangle read by rows: T(n,k) is the number of Schroeder paths of length 2n having exactly k down steps hitting the x-axis.
 * @author Gregory Morse
 */
public class A101275 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A101275() {
    super(0, Mode.SCHROEDER, Statistic.RETURN, 0, 0, n -> n);
  }
}
