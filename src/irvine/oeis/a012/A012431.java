package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012431 Expansion of e.g.f. sech(arctan(x)*sin(x)) (only even powers).
 * @author Sean A. Irvine
 */
public class A012431 extends EgfSequence {

  /** Construct the sequence. */
  public A012431() {
    super(0, 2, "sech((atan(x)*sin(x)))");
  }
}
