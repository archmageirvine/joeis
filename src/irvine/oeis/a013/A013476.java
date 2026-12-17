package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013476 Coefficient of x^(4*n+2) in e.g.f. arcsinh(cos(x) - cosh(x)).
 * @author Sean A. Irvine
 */
public class A013476 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013476() {
    super(0, 2, 4, "asinh((cos(x)-cosh(x)))");
  }
}
