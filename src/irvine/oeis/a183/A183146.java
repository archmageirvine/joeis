package irvine.oeis.a183;

import irvine.oeis.gf.DiagonalBinomialPowerSum;

/**
 * A183146 G.f.: Sum_{n&gt;=0} [Sum_{k=0..n} C(n,k)^2*x^k]^3 * x^n.
 * @author Gregory Morse
 */
public class A183146 extends DiagonalBinomialPowerSum {

  /** Construct the sequence. */
  public A183146() {
    super(2, 3, false);
  }
}
