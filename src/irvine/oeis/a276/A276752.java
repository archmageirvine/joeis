package irvine.oeis.a276;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A276752 G.f.: exp( Sum_{n&gt;=1} [Sum_{k&gt;=1} k^(2*n) * x^k]^n / n ), a power series in x with integer coefficients.
 * @author Gregory Morse
 */
public class A276752 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A276752() {
    super(new A276754());
  }
}
