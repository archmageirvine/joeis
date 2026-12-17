package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012284 Expansion of e.g.f. sinh(sin(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012284 extends EgfSequence {

  /** Construct the sequence. */
  public A012284() {
    super(0, "sinh((sin(x)*log(1+x)))");
  }
}
