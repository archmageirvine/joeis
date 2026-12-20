package irvine.oeis.a055;

import irvine.oeis.gf.GfSequence;

/**
 * A055786 Numerators of Taylor series expansion of arcsin(x). Also arises from arccos(x), arccsc(x), arcsec(x), arcsinh(x).
 * @author Sean A. Irvine
 */
public class A055786 extends GfSequence {

  /** Construct the sequence. */
  public A055786() {
    super(0, 2, "asin(x)");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 1);
  }
}
