package irvine.oeis.a298;

import irvine.oeis.gf.EgfSequence;

/**
 * A298245 Expansion of e.g.f. exp(cos(tanh(x))-1) (even powers only).
 *
 * E.g.f.: exp(cos(tanh(x))-1), even powers
 * @author Georg Fischer
 */
public class A298245 extends EgfSequence {

  /** Construct the sequence. */
  public A298245() {
    super(0, 2, "exp((cos(tanh(x))-1))");
  }
}
