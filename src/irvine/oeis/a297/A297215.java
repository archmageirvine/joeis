package irvine.oeis.a297;

import irvine.oeis.gf.EgfSequence;

/**
 * A297215 Expansion of e.g.f. exp(cos(tan(x))-1) (even powers only).
 *
 * E.g.f.: exp(cos(tan(x))-1), even powers
 * @author Georg Fischer
 */
public class A297215 extends EgfSequence {

  /** Construct the sequence. */
  public A297215() {
    super(0, 2, "exp((cos(tan(x))-1))");
  }
}
