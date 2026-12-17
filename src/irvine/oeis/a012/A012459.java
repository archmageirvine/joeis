package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012459 Expansion of e.g.f. arctan(arctan(x)*arctan(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A012459 extends EgfSequence {

  /** Construct the sequence. */
  public A012459() {
    super(0, 2, "atan((atan(x)^2))");
  }
}
