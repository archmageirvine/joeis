package irvine.oeis.a009;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A009497 Expansion of e.g.f. sin(sinh(x)*sin(x))/2 in odd powers of x^2.
 * @author Sean A. Irvine
 */
public class A009497 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A009497() {
    super(0, 2, 4, "(sin((sinh(x)*sin(x))))/2");
  }
}
