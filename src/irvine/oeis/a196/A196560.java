package irvine.oeis.a196;

import irvine.oeis.gf.DiagonalBinomialPowerSum;

/**
 * A196560 G.f.: exp( Sum_{n&gt;=1} [Sum_{k=0..n} C(n,k)^4 * x^k]^2 * x^n/n ).
 * @author Gregory Morse
 */
public class A196560 extends DiagonalBinomialPowerSum {

  /** Construct the sequence. */
  public A196560() {
    super(4, 2, true);
  }
}
