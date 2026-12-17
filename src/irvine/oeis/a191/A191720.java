package irvine.oeis.a191;

import irvine.oeis.gf.EgfSequence;

/**
 * A191720 Expansion of e.g.f. arctan(exp(x)-1).
 *
 * E.g.f.: arctan(exp(x)-1)
 * @author Georg Fischer
 */
public class A191720 extends EgfSequence {

  /** Construct the sequence. */
  public A191720() {
    super(1, "atan((exp(x)-1))");
  }
}
