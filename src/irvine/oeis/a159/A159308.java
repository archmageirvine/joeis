package irvine.oeis.a159;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A159308 G.f.: A(x) = exp( Sum_{n&gt;=1} (1 + sigma(n)*x)^n * x^n/n ).
 * @author Gregory Morse
 */
public class A159308 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A159308() {
    super(new A159309());
  }
}
