package irvine.oeis.a183;

import irvine.oeis.gf.DiagonalBinomialPowerSum;

/**
 * A183166 G.f.: Sum_{n&gt;=0} [Sum_{k=0..n} C(n,k)^2*x^k]^n*x^n.
 * @author Gregory Morse
 */
public class A183166 extends DiagonalBinomialPowerSum {

  /** Construct the sequence. */
  public A183166() {
    super(2, 0, false);
  }
}
