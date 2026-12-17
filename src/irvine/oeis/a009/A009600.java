package irvine.oeis.a009;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A009600 Expansion of e.g.f. sin(tan(x))*x/2 (even powers only).
 * @author Sean A. Irvine
 */
public class A009600 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A009600() {
    super(0, 2, 4, "(sinh((sinh(x)*sin(x))))/2");
  }
}
