package irvine.oeis.a002;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A002550 Denominators of coefficients of log(1+x)/sqrt(1+x).
 * @author Sean A. Irvine
 */
public class A002550 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A002550() {
    super(1, "log(1+x)/sqrt(1+x)");
  }
}
