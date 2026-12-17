package irvine.oeis.a297;

import irvine.oeis.gf.EgfSequence;

/**
 * A297214 Expansion of e.g.f. exp(cos(sin(x))-1) (even powers only).
 *
 * E.g.f.: exp(cos(sin(x))-1), even powers
 * @author Georg Fischer
 */
public class A297214 extends EgfSequence {

  /** Construct the sequence. */
  public A297214() {
    super(0, 2, "exp((cos(sin(x))-1))");
  }
}
