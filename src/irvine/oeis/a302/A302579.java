package irvine.oeis.a302;

import irvine.oeis.gf.EgfSequence;

/**
 * A302579 Expansion of e.g.f. exp(cosh(x)/cos(x)-1) (even powers only).
 *
 * E.g.f.: exp(cosh(x)/cos(x)-1), even powers
 * @author Georg Fischer
 */
public class A302579 extends EgfSequence {

  /** Construct the sequence. */
  public A302579() {
    super(0, 2, "exp(((cosh(x)/cos(x))-1))");
  }
}
