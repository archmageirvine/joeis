package irvine.oeis.a068;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A068557 From denominators in expansion of tan(arcsinh(x)) - sin(arctanh(x)).
 * @author Sean A. Irvine
 */
public class A068557 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A068557() {
    super(0, 2, new A068556().s());
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 1);
  }
}
