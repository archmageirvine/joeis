package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013472 Coefficient of [x^(4*n+2)] in e.g.f. tan(cosh(x) - cos(x)).
 * @author Sean A. Irvine
 */
public class A013472 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013472() {
    super(0, 2, 4, "tan((cosh(x)-cos(x)))");
  }
}
