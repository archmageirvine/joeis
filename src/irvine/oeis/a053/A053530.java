package irvine.oeis.a053;

import irvine.oeis.gf.EgfSequence;

/**
 * A053530 Expansion of e.g.f.: exp(-x - x^2/2 + x*exp(x)).
 *
 * E.g.f.: exp(-x - x^2/2 + x*exp(x))
 * @author Georg Fischer
 */
public class A053530 extends EgfSequence {

  /** Construct the sequence. */
  public A053530() {
    super(0, "exp((((-x)-((x^2)/2))+(x*exp(x))))");
  }
}
