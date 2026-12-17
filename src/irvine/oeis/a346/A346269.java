package irvine.oeis.a346;

import irvine.oeis.gf.EgfSequence;

/**
 * A346269 Expansion of e.g.f. 1/(2 - x^2 - exp(x)).
 *
 * E.g.f.: 1/(2 - x^2 - exp(x))
 * @author Georg Fischer
 */
public class A346269 extends EgfSequence {

  /** Construct the sequence. */
  public A346269() {
    super(0, "1/((2-(x^2))-exp(x))");
  }
}
