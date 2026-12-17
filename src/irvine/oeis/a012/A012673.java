package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012673 Expansion of e.g.f. tanh(tanh(x)*tan(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A012673 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012673() {
    super(0, 2, 4, "tanh((tanh(x)*tan(x)))");
  }
}
