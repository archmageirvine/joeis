package irvine.oeis.a009;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A009722 Expansion of tan(tanh(x)*tan(x))/2.
 * @author Sean A. Irvine
 */
public class A009722 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A009722() {
    super(0, 2, 4, "(tan((tanh(x)*tan(x))))/2");
  }
}
