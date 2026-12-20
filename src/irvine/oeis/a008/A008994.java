package irvine.oeis.a008;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A008994 Denominators of coefficients in expansion of cube root of sin(x).
 * @author Sean A. Irvine
 */
public class A008994 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A008994() {
    super(0, 2, new A008993().s());
  }
}
