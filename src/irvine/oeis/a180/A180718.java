package irvine.oeis.a180;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A180718 G.f.: exp( Sum_{n&gt;=0} [ Sum_{k=0..n} C(n,k)^2*x^k ]^2* x^n/n ).
 * @author Gregory Morse
 */
public class A180718 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A180718() {
    super(new A180719());
  }
}
