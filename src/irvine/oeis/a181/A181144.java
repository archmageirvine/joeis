package irvine.oeis.a181;

import irvine.oeis.triangle.BinomialPowerCycleTriangle;

/**
 * A181144 G.f.: A(x,y) = exp( Sum_{n&gt;=1} [Sum_{k=0..n} C(n,k)^4*y^k] * x^n/n ) = Sum_{n&gt;=0,k=0..n} T(n,k)*x^n*y^k, as a triangle of coefficients T(n,k) read by rows.
 * @author Gregory Morse
 */
public class A181144 extends BinomialPowerCycleTriangle {

  /** Construct the sequence. */
  public A181144() {
    super(4, 1, false);
  }
}
