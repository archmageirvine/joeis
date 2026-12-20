package irvine.oeis.a091;

import irvine.oeis.gf.GfSequence;

/**
 * A091912 Numerators of Taylor series for log(tan(x)+1/cos(x)).
 * @author Sean A. Irvine
 */
public class A091912 extends GfSequence {

  /** Construct the sequence. */
  public A091912() {
    super(0, 2, "asinh(tan(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 1);
  }
}
