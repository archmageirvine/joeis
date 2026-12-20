package irvine.oeis.a096;

import irvine.oeis.gf.GfSequence;

/**
 * A096664 Numerators of terms in series expansion of sin(tan(x)).
 * @author Sean A. Irvine
 */
public class A096664 extends GfSequence {

  /** Construct the sequence. */
  public A096664() {
    super(0, 2, "sin(tan(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 1);
  }
}
