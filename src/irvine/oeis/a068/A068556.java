package irvine.oeis.a068;

import irvine.oeis.gf.GfSequence;

/**
 * A068556 From numerators in expansion of tan(arcsinh(x)) - sin(arctanh(x)).
 * @author Sean A. Irvine
 */
public class A068556 extends GfSequence {

  /** Construct the sequence. */
  public A068556() {
    super(0, 2, "tan(asinh(x))-sin(atanh(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 1);
  }
}
