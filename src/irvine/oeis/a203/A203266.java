package irvine.oeis.a203;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A203266 G.f.: A(x) = exp( Sum_{n&gt;=1} G_n(x^n)^2 * x^n/n ) such that G_n(x^n) = Product_{k=0..n-1} A(u^k*x) where u is an n-th root of unity.
 * @author Gregory Morse
 */
public class A203266 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A203266() {
    super(new A203265());
  }
}
