package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013196 Expansion of e.g.f. log(sec(x) + arctan(x)).
 * @author Sean A. Irvine
 */
public class A013196 extends EgfSequence {

  /** Construct the sequence. */
  public A013196() {
    super(0, "log((sec(x)+atan(x)))");
  }
}
