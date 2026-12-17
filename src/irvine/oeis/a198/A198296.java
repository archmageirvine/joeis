package irvine.oeis.a198;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A198296 G.f.: exp( Sum_{n&gt;=1} (x^n/n) / Product_{d|n} (1 - d*x^n) ).
 * @author Gregory Morse
 */
public class A198296 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A198296() {
    super(new A198299());
  }
}
