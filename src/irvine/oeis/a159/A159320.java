package irvine.oeis.a159;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A159320 G.f.: A(x) = exp( Sum_{n&gt;=1} (1 + C(2n-1,n-1)*x)^n * x^n/n ).
 * @author Gregory Morse
 */
public class A159320 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A159320() {
    super(new A159321());
  }
}
