package irvine.oeis.a207;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A207137 G.f.: exp( Sum_{n&gt;=1} x^n/n * Sum_{k=0..n} binomial(n^2, k*(n-k))*x^k ).
 * @author Gregory Morse
 */
public class A207137 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A207137() {
    super(new A207138());
  }
}
