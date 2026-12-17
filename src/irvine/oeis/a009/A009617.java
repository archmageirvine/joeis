package irvine.oeis.a009;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A009617 Expansion of e.g.f. sinh(tanh(x)*tan(x))/2 in odd powers of x^2.
 * @author Sean A. Irvine
 */
public class A009617 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A009617() {
    super(0, 2, 4, "(sinh((tanh(x)*tan(x))))/2");
  }
}
