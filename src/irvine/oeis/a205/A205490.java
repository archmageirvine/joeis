package irvine.oeis.a205;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A205490 G.f.: exp( Sum_{n&gt;=1} (x^n/n) / Product_{d|n} (1 - d*x^d)^n ).
 * @author Gregory Morse
 */
public class A205490 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A205490() {
    super(new A205491());
  }
}
