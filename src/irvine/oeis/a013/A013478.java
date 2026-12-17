package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013478 E.g.f. -arctanh(cos(x)-cosh(x)), coefficients of (4*i+2) only.
 * @author Sean A. Irvine
 */
public class A013478 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013478() {
    super(0, 2, 4, "atanh((cosh(x)-cos(x)))");
  }
}
