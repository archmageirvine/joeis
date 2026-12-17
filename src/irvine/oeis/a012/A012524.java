package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012524 Expansion of sin(sinh(x)*sin(x)).
 * @author Sean A. Irvine
 */
public class A012524 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012524() {
    super(0, 2, 4, "sin((sinh(x)*sin(x)))");
  }
}
