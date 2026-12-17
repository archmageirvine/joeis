package irvine.oeis.a240;

import irvine.oeis.gf.EgfSequence;

/**
 * A240989 Expansion of e.g.f. exp(x^2 * (exp(x) - 1)).
 *
 * E.g.f.: exp(x^2 * (exp(x) - 1))
 * @author Georg Fischer
 */
public class A240989 extends EgfSequence {

  /** Construct the sequence. */
  public A240989() {
    super(0, "exp(((x^2)*(exp(x)-1)))");
  }
}
