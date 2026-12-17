package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013470 Coefficient of [x^(4*n+2)] in e.g.f. sin(cos(x) - cosh(x)).
 * @author Sean A. Irvine
 */
public class A013470 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013470() {
    super(0, 2, 4, "sin((cos(x)-cosh(x)))");
  }
}
