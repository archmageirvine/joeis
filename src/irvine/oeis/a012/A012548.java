package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012548 Expansion of e.g.f. arctan(sinh(x)*tan(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A012548 extends EgfSequence {

  /** Construct the sequence. */
  public A012548() {
    super(0, 2, "atan((sinh(x)*tan(x)))");
  }
}
