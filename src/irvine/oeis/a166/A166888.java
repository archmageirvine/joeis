package irvine.oeis.a166;

import irvine.oeis.PolynomialIterationSequence;

/**
 * A166888 Triangle T(n,k), read by rows n&gt;=0 with terms k=1..3^n, where row n lists the coefficients in the n-th iteration of x*(1+x)^2.
 * iteration of x*(1+x)^2.
 * @author Gregory Morse
 */
public class A166888 extends PolynomialIterationSequence {

  /** Construct the sequence. */
  public A166888() {
    super(0, 1, 2, 1);
  }
}
