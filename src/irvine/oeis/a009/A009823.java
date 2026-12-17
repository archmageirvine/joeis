package irvine.oeis.a009;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A009823 Expansion of tanh(tanh(x)*tan(x))/2.
 * @author Sean A. Irvine
 */
public class A009823 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A009823() {
    super(0, 2, 4, "(tanh((tanh(x)*tan(x))))/2");
  }
}
