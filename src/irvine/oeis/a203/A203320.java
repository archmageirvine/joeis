package irvine.oeis.a203;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A203320 G.f.: exp( Sum_{n&gt;=1} x^n/n * exp( Sum_{k&gt;=1} sigma(n*k) * x^(n*k)/k ) ).
 * @author Gregory Morse
 */
public class A203320 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A203320() {
    super(new A203321());
  }
}
