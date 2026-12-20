package irvine.oeis.a045;

import irvine.oeis.gf.GfSequence;

/**
 * A045688 Numerators of expansion of tan(sin(x)) - sin(tan(x)).
 * @author Sean A. Irvine
 */
public class A045688 extends GfSequence {

  /** Construct the sequence. */
  public A045688() {
    super(0, 2, "tan(sin(x))-sin(tan(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 1);
  }
}
