package irvine.oeis.a205;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A205476 G.f.: exp( Sum_{n&gt;=1} (x^n/n) * Product_{d|n} (1 + n*x^d/d) ).
 * @author Gregory Morse
 */
public class A205476 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A205476() {
    super(new A205477());
  }
}
