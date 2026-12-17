package irvine.oeis.a206;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A206850 G.f.: exp( Sum_{n&gt;=1} x^n/n * Sum_{k=0..n} binomial(n^2, k^2) * x^k ).
 * @author Gregory Morse
 */
public class A206850 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A206850() {
    super(new A206851());
  }
}
