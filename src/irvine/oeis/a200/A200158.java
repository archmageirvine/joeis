package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200158 Number of 0..n arrays x(0..6) of 7 elements with zero 6th difference.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200158 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200158() {
    super(7, 6);
  }
}
