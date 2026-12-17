package irvine.oeis.a156;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A156100 G.f.: A(x) = exp( Sum_{n&gt;=1} (1 + 2^n*x)^n * x^n/n ).
 * @author Gregory Morse
 */
public class A156100 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A156100() {
    super(new A156101());
  }
}
