package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012678 Expansion of e.g.f. arcsin(tanh(x)*arctan(x)) (only even powers).
 * @author Sean A. Irvine
 */
public class A012678 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012678() {
    super(0, 2, 2, "asin((tanh(x)*atan(x)))");
  }
}
