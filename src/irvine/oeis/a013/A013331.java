package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013331 Expansion of e.g.f. arctan(exp(x) - sec(x)).
 * @author Sean A. Irvine
 */
public class A013331 extends EgfSequence {

  /** Construct the sequence. */
  public A013331() {
    super(0, "atan((exp(x)-sec(x)))");
  }
}
