package irvine.oeis.a288;

import irvine.oeis.gf.EgfSequence;

/**
 * A288269 Expansion of e.g.f.: exp(Sum_{k&gt;=1} (k-1)*k*x^k).
 *
 * E.g.f.: exp(2*x^2/(1 - x)^3)
 * @author Georg Fischer
 */
public class A288269 extends EgfSequence {

  /** Construct the sequence. */
  public A288269() {
    super(0, "exp(((2*x^2)/((1-x)^3)))");
  }
}
