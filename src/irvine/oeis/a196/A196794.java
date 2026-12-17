package irvine.oeis.a196;

import irvine.oeis.gf.EgfSequence;

/**
 * A196794 a(n) = Sum_{k=0..n} binomial(n,k)*2^k*(k+1)^(n-k).
 *
 * E.g.f.: exp(x + 2*x*exp(x))
 * @author Georg Fischer
 */
public class A196794 extends EgfSequence {

  /** Construct the sequence. */
  public A196794() {
    super(0, "exp((x+((2*x)*exp(x))))");
  }
}
