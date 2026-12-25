package irvine.oeis.a196;

import irvine.oeis.gf.DiagonalBinomialPowerSum;

/**
 * A196559 G.f.: exp( Sum_{n&gt;=1} [Sum_{k=0..n} C(n,k)^3 * x^k]^2 * x^n/n ).
 * @author Gregory Morse
 */
public class A196559 extends DiagonalBinomialPowerSum {

  /** Construct the sequence. */
  public A196559() {
    super(3, 2, true);
  }
}
