package irvine.oeis.a205;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A205486 G.f.: exp( Sum_{n&gt;=1} (x^n/n) / Product_{d|n} (1 - d*x^(n/d))^d ).
 * @author Gregory Morse
 */
public class A205486 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A205486() {
    super(new A205487());
  }
}
