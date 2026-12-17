package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012667 Expansion of sin(tanh(x)*tan(x)).
 * @author Sean A. Irvine
 */
public class A012667 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012667() {
    super(0, 2, 4, "sin((tanh(x)*tan(x)))");
  }
}
