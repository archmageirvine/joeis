package irvine.oeis.a276;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A276751 G.f.: exp( Sum_{n&gt;=1} [Sum_{k&gt;=1} k^(2*n-1) * x^k]^n / n ), a power series in x with integer coefficients.
 * @author Gregory Morse
 */
public class A276751 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A276751() {
    super(new A276753());
  }
}
