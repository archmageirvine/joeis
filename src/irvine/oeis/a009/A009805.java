package irvine.oeis.a009;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A009805 Expansion of e.g.f. tanh(sinh(x)*sin(x))/2 in odd powers of x^2.
 * @author Sean A. Irvine
 */
public class A009805 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A009805() {
    super(0, 2, 4, "(tanh((sinh(x)*sin(x))))/2");
  }
}
