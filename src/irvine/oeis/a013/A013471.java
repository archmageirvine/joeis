package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013471 Coefficient of [x^(4*n+2)] in e.g.f. arcsin(cosh(x) - cos(x)).
 * @author Sean A. Irvine
 */
public class A013471 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013471() {
    super(0, 2, 4, "asin((cosh(x)-cos(x)))");
  }
}
