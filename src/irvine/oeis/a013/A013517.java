package irvine.oeis.a013;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A013517 Denominator of [x^(2n+1)] in the Taylor expansion sin(cosec(x)-cot(x))= x/2 + x^3/48 - x^5/1280 - 55*x^7/129024 - 143*x^9/1769472 + ...
 * @author Sean A. Irvine
 */
public class A013517 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A013517() {
    super(0, 2, "sin(tan(x/2))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 1);
  }
}
