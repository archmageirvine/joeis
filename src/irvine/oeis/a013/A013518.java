package irvine.oeis.a013;

import irvine.oeis.gf.GfSequence;

/**
 * A013518 Numerator of [x^(2n+1)] in the Taylor expansion arcsin(cosec(x)-cot(x)) = x/2 + x^3/16 + 3*x^5/256 + 83*x^7/30720 + 8887*x^9/12386304 + ...
 * @author Sean A. Irvine
 */
public class A013518 extends GfSequence {

  /** Construct the sequence. */
  public A013518() {
    super(0, 2, "asin(tan(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 1);
  }
}
