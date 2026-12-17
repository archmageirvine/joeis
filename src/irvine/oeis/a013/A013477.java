package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013477 Coefficient of [x^(4*n+2)] in expansion of e.g.f. tanh(cos(x) - cosh(x)).
 * @author Sean A. Irvine
 */
public class A013477 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013477() {
    super(0, 2, 4, "tanh((cos(x)-cosh(x)))");
  }
}
