package irvine.oeis.a013;

import irvine.oeis.gf.GfSequence;

/**
 * A013524 Numerator of [x^(2n+1)] of the Taylor expansion tanh(cosec(x) - cot(x)).
 * @author Sean A. Irvine
 */
public class A013524 extends GfSequence {

  /** Construct the sequence. */
  public A013524() {
    super(0, 2, "tanh(tan(x/2))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 1;
  }
}
