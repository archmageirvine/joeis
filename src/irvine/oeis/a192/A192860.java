package irvine.oeis.a192;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A192860 G.f.: exp( Sum_{n&gt;=1} (Sum_{d|n} d*x^d)^n/n ).
 * @author Gregory Morse
 */
public class A192860 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A192860() {
    super(new A192859());
  }
}
