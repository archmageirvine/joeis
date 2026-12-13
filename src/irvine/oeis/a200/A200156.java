package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200156 Number of 0..n arrays x(0..4) of 5 elements with zero 4th difference.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200156 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200156() {
    super(5, 4);
  }
}
