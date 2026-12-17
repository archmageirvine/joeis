package irvine.oeis.a205;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A205482 G.f.: exp( Sum_{n&gt;=1} x^n/n * Product_{d|n} (1 + d*x^n)^d ).
 * @author Gregory Morse
 */
public class A205482 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A205482() {
    super(new A205483());
  }
}
