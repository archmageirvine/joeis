package irvine.oeis.a205;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A205488 G.f.: exp( Sum_{n&gt;=1} (x^n/n) / Product_{d|n} (1 - d*x^n)^d ).
 * @author Gregory Morse
 */
public class A205488 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A205488() {
    super(new A205489());
  }
}
