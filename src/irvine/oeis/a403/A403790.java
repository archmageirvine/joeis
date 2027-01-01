package irvine.oeis.a403;

import irvine.oeis.gf.GfSequence;

/**
 * A403790 a(1) = 1; for n &gt; 1, a(n) = a(n-1)/n if n is prime and divides a(n-1), otherwise a(n) = a(n-1) + n.
 * @author Sean A. Irvine
 */
public class A403790 extends GfSequence {

  /** Construct the sequence. */
  public A403790() {
    super(1, "x*(1 - 5*x^2 + 10*x^3 - 14*x^4 + 18*x^5 - 22*x^6 + 26*x^7 - 13*x^8)/(1 - x)^3");
  }
}
