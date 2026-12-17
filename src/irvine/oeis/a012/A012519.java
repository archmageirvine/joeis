package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012519 Expansion of e.g.f. arcsin(sinh(x) * exp(x)).
 * @author Sean A. Irvine
 */
public class A012519 extends EgfSequence {

  /** Construct the sequence. */
  public A012519() {
    super(0, "asin((sinh(x)*exp(x)))");
  }
}
