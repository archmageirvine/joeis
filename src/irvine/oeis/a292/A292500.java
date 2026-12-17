package irvine.oeis.a292;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A292500 G.f.: exp( Sum_{n&gt;=1} [ Sum_{k&gt;=1} (2*k-1)^n * x^k ]^n / n ).
 * @author Gregory Morse
 */
public class A292500 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A292500() {
    super(new A292502());
  }
}
