package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012529 Expansion of tanh(sinh(x)*sin(x)).
 * @author Sean A. Irvine
 */
public class A012529 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012529() {
    super(0, 2, 4, "tanh((sinh(x)*sin(x)))");
  }
}
