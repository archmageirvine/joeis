package irvine.oeis.a218;

import irvine.oeis.triangle.BinomialPowerCycleTriangle;

/**
 * A218115 G.f.: A(x,y) = exp( Sum_{n&gt;=1} [Sum_{k=0..n} C(n,k)^5 * y^k] * x^n/n ) = Sum_{n&gt;=0,k=0..n} T(n,k)*x^n*y^k, as a triangle of coefficients T(n,k) read by rows.
 * @author Gregory Morse
 */
public class A218115 extends BinomialPowerCycleTriangle {

  /** Construct the sequence. */
  public A218115() {
    super(5, 1, false);
  }
}
