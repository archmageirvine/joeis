package irvine.oeis.a013;

import irvine.oeis.gf.GfSequence;

/**
 * A013522 Numerator of [x^(2n+1)] in the Taylor expansion sinh(cosec(x)-cotan(x))= x/2 +x^3/16 +37*x^5/3840 +137*x^7/92160 +41641*x^9/185794560 + 3887*x^11/117964800 +...
 * @author Sean A. Irvine
 */
public class A013522 extends GfSequence {

  /** Construct the sequence. */
  public A013522() {
    super(0, 2, "sinh(tan(x/2))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 1;
  }
}
