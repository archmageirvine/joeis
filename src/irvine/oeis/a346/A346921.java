package irvine.oeis.a346;

import irvine.oeis.gf.EgfSequence;

/**
 * A346921 Expansion of e.g.f. 1 / (1 - log(1 - x)^2 / 2).
 *
 * E.g.f.: 1 / (1 - log(1 - x)^2 / 2)
 * @author Georg Fischer
 */
public class A346921 extends EgfSequence {

  /** Construct the sequence. */
  public A346921() {
    super(0, "1/(1-((log((1-x))^2)/2))");
  }
}
