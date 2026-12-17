package irvine.oeis.a276;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A276906 G.f.: exp( Sum_{n&gt;=1} [ Sum_{k&gt;=1} k^n * x^(2*k-1) ]^n / n ), a power series in x with integer coefficients.
 * @author Gregory Morse
 */
public class A276906 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A276906() {
    super(new A276907());
  }
}
