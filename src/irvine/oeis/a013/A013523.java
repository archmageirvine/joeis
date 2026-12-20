package irvine.oeis.a013;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A013523 Denominator of [x^(2n+1)] in the Taylor expansion arcsinh(cosec(x) - cot(x)).
 * @author Sean A. Irvine
 */
public class A013523 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A013523() {
    super(0, 2, "asinh(tan(x/2))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 1);
  }
}
