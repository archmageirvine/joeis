package irvine.oeis.a002;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A002595 Denominators of Taylor series expansion of arcsin(x). Also arises from arccos(x), arccsc(x), arcsec(x), arcsinh(x).
 * @author Sean A. Irvine
 */
public class A002595 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A002595() {
    super(0, 2, "asin(x)");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 1;
  }
}
