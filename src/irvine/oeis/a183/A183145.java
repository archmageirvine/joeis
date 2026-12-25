package irvine.oeis.a183;

import irvine.oeis.gf.DiagonalBinomialPowerSum;

/**
 * A183145 G.f.: Sum_{n&gt;=0} [Sum_{k=0..n} C(n,k)^3*x^k]^2 * x^n.
 * @author Gregory Morse
 */
public class A183145 extends DiagonalBinomialPowerSum {

  /** Construct the sequence. */
  public A183145() {
    super(3, 2, false);
  }
}
