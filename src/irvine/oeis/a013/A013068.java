package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013068 Expansion of e.g.f. log(sinh(x) + cos(x)).
 * @author Sean A. Irvine
 */
public class A013068 extends EgfSequence {

  /** Construct the sequence. */
  public A013068() {
    super(0, "log(sinh(x)+cos(x))");
  }
}
