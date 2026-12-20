package irvine.oeis.a002;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A002552 Denominators of coefficients in Taylor series expansion of log(1+x)^2/sqrt(1+x).
 * @author Sean A. Irvine
 */
public class A002552 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A002552() {
    super(1, new A002551().s());
  }
}
