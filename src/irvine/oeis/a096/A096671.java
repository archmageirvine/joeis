package irvine.oeis.a096;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A096671 Denominators of terms in series expansion of sin(tan(x)), odd powers only.
 * @author Sean A. Irvine
 */
public class A096671 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A096671() {
    super(0, 2, "sin(tan(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 1);
  }
}
