package irvine.oeis.a346;

import irvine.oeis.gf.EgfSequence;

/**
 * A346888 Expansion of e.g.f. 1 / (1 - x^2 * exp(x) / 2).
 *
 * E.g.f.: 1 / (1 - x^2 * exp(x) / 2)
 * @author Georg Fischer
 */
public class A346888 extends EgfSequence {

  /** Construct the sequence. */
  public A346888() {
    super(0, "1/(1-(((x^2)*exp(x))/2))");
  }
}
