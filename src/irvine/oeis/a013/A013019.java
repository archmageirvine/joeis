package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013019 Expansion of e.g.f. sinh(sinh(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A013019 extends EgfSequence {

  /** Construct the sequence. */
  public A013019() {
    super(0, "sinh((sinh(x)+log(1+x)))");
  }
}
