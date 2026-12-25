package irvine.oeis.a180;

import irvine.oeis.gf.DiagonalBinomialPowerSum;

/**
 * A180717 G.f.: Sum_{n&gt;=0} [Sum_{k=0..n} C(n,k)^2*x^k]^2 * x^n.
 * @author Gregory Morse
 */
public class A180717 extends DiagonalBinomialPowerSum {

  /** Construct the sequence. */
  public A180717() {
    super(2, 2, false);
  }
}
