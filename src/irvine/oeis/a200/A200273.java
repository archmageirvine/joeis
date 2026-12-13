package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200273 Number of 0..n arrays x(0..5) of 6 elements with zero 3rd differences.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200273 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200273() {
    super(6, 3);
  }
}
