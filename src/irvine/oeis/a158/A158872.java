package irvine.oeis.a158;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A158872 G.f.: A(x) = exp(Sum_{n&gt;=1} A158873(n)*x^n/n) = exp(Sum_{n&gt;=1} (1 + A158873(n)*x)^n*x^n/n).
 * @author Gregory Morse
 */
public class A158872 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A158872() {
    super(new A158873());
  }
}
