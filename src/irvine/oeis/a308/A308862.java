package irvine.oeis.a308;

import irvine.oeis.gf.EgfSequence;

/**
 * A308862 Expansion of e.g.f. 1/(1 - x*(1 + 3*x + x^2)*exp(x)).
 *
 * E.g.f.: 1/(1 - x*(1 + 3*x + x^2)*exp(x))
 * @author Georg Fischer
 */
public class A308862 extends EgfSequence {

  /** Construct the sequence. */
  public A308862() {
    super(0, "1/(1-((x*((1+(3*x))+(x^2)))*exp(x)))");
  }
}
