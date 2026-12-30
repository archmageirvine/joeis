package irvine.oeis.a053;

import irvine.oeis.recur.LinearRecurrence;

/**
 * A053168 Hamming weights (or nonlinearity) of degree 4 rotation-symmetric functions.
 * @author Gregory Morse
 */
public class A053168 extends LinearRecurrence {

  /** Construct the sequence. */
  public A053168() {
    // Signed cyclic run counts have denominator 1 - 2*(x^2 + ... + x^4).
    // Hamming weight also contributes 1 - 2*x. At n = 4 there is only one monomial.
    super(4, new long[] {-4, -2, -2, 2, 2}, new long[] {6, 6, 22, 40, 100}, 1);
  }
}
