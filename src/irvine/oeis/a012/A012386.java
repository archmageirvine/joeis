package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012386 Expansion of e.g.f. sech(tan(x)*arcsin(x)) (only even powers).
 * @author Sean A. Irvine
 */
public class A012386 extends EgfSequence {

  /** Construct the sequence. */
  public A012386() {
    super(0, 2, "sech((tan(x)*asin(x)))");
  }
}
