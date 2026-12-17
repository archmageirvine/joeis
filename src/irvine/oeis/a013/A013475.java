package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013475 Coefficient of [x^(4*n+2)] in e.g.f. sinh(cosh(x) - cos(x)).
 * @author Sean A. Irvine
 */
public class A013475 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013475() {
    super(0, 2, 4, "sinh((cosh(x)-cos(x)))");
  }
}
