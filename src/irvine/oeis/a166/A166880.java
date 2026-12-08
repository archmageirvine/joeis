package irvine.oeis.a166;

import irvine.oeis.PolynomialIterationSequence;

/**
 * A166880 Triangle T(n,k), read by rows n&gt;=0 with terms k=1..3^n, where row n lists the coefficients in the n-th iteration of (x+x^2+x^3).
 * iteration of (x+x^2+x^3).
 * @author Gregory Morse
 */
public class A166880 extends PolynomialIterationSequence {

  /** Construct the sequence. */
  public A166880() {
    super(0, 1, 1, 1);
  }
}
