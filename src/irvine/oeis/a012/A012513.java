package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012513 Expansion of e.g.f. arctan(sinh(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012513 extends EgfSequence {

  /** Construct the sequence. */
  public A012513() {
    super(0, "atan((sinh(x)*log(1+x)))");
  }
}
