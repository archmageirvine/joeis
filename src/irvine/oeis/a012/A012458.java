package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012458 Expansion of e.g.f. arcsin(arctan(x)^2), even powers only.
 * @author Sean A. Irvine
 */
public class A012458 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012458() {
    super(0, 2, 2, "asin((atan(x)^2))");
  }
}
