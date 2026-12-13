package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200083 Number of 0..n arrays x(0..4) of 5 elements with zero 3rd differences.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200083 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200083() {
    super(5, 3);
  }
}
