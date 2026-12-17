package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012520 Expansion of e.g.f. arctan(sinh(x) * exp(x)).
 * @author Sean A. Irvine
 */
public class A012520 extends EgfSequence {

  /** Construct the sequence. */
  public A012520() {
    super(0, "atan((sinh(x)*exp(x)))");
  }
}
