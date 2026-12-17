package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012669 Expansion of tan(tanh(x)*tan(x)).
 * @author Sean A. Irvine
 */
public class A012669 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012669() {
    super(0, 2, 4, "tan((tanh(x)*tan(x)))");
  }
}
