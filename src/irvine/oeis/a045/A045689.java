package irvine.oeis.a045;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A045689 Denominators of expansion of tan(sin(x)) - sin(tan(x)).
 * @author Sean A. Irvine
 */
public class A045689 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A045689() {
    super(0, 2, new A045688().s());
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 1);
  }
}
