package irvine.oeis.a288;

import irvine.oeis.gf.EgfSequence;

/**
 * A288268 Expansion of e.g.f.: exp(Sum_{k&gt;=1} (k-1)*x^k/k).
 *
 * E.g.f.: (1 - x) * exp(x/(1 - x))
 * @author Georg Fischer
 */
public class A288268 extends EgfSequence {

  /** Construct the sequence. */
  public A288268() {
    super(0, "(1-x)*exp((x/(1-x)))");
  }
}
