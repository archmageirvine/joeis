package irvine.oeis.a024;

import irvine.oeis.gf.EgfSequence;

/**
 * A024348 Expansion of tan(x^2).
 * @author Sean A. Irvine
 */
public class A024348 extends EgfSequence {

  /** Construct the sequence. */
  public A024348() {
    super(0, 4, "tan(x^2)");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 2);
  }
}
