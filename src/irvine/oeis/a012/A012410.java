package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012410 Expansion of e.g.f. arcsin(arctan(x) * exp(x)).
 * @author Sean A. Irvine
 */
public class A012410 extends EgfSequence {

  /** Construct the sequence. */
  public A012410() {
    super(0, "asin((atan(x)*exp(x)))");
  }
}
