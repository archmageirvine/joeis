package irvine.oeis.a198;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A198304 G.f.: exp( Sum_{n&gt;=1} (x^n/n) / Product_{d|n} (1 - n*x^d/d) ).
 * @author Gregory Morse
 */
public class A198304 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A198304() {
    super(new A198305());
  }
}
