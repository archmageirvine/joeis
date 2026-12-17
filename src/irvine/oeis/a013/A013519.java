package irvine.oeis.a013;

import irvine.oeis.gf.GfSequence;

/**
 * A013519 Numerator of [x^(2n+1)] in the Taylor expansion tan(cosec(x)-cot(x)).
 * @author Sean A. Irvine
 */
public class A013519 extends GfSequence {

  /** Construct the sequence. */
  public A013519() {
    super(0, 2, "tan(tan(x/2))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 1;
  }
}
