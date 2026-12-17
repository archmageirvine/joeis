package irvine.oeis.a205;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A205478 G.f.: exp( Sum_{n&gt;=1} (x^n/n) * Product_{d|n} (1 + d*x^n) ).
 * @author Gregory Morse
 */
public class A205478 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A205478() {
    super(new A205479());
  }
}
