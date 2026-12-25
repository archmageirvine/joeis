package irvine.oeis.a181;

import irvine.oeis.triangle.BinomialPowerCycleTriangle;

/**
 * A181145 G.f.: exp( Sum_{n&gt;=1} [Sum_{k=0..2n} C(2n,k)^2*y^k]*x^n/n ) = Sum_{n&gt;=0,k=0..2n} T(n,k)*x^n*y^k, as a triangle of coefficients T(n,k) read by rows.
 * @author Gregory Morse
 */
public class A181145 extends BinomialPowerCycleTriangle {

  /** Construct the sequence. */
  public A181145() {
    super(2, 2, false);
  }
}
