package irvine.oeis.a075;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A075267 Denominator of the coefficient of x^n in log(-log(1-x)/x).
 * @author Sean A. Irvine
 */
public class A075267 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A075267() {
    super(1, "log(-log(1-x)/x)");
  }
}
