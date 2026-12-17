package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012297 Expansion of e.g.f. arctan(sin(x)*sin(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A012297 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012297() {
    super(0, 2, 2, "atan((sin(x)^2))");
  }
}
