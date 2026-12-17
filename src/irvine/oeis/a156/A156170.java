package irvine.oeis.a156;

import irvine.oeis.a276.A276750;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A156170 G.f.: exp( Sum_{n&gt;=1} [Sum_{k&gt;=1} k^n*x^k]^n/n ), a power series in x with integer coefficients.
 * @author Gregory Morse
 */
public class A156170 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A156170() {
    super(new A276750());
  }
}
