package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200330 Number of 0..n arrays x(0..6) of 7 elements with zero 3rd differences.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200330 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200330() {
    super(7, 3);
  }
}
