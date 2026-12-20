package irvine.oeis.a024;

import irvine.oeis.gf.EgfSequence;

/**
 * A024342 Expansion of e.g.f. tanh(x)*tan(x), coefficients of powers x^(4*n+2).
 * @author Sean A. Irvine
 */
public class A024342 extends EgfSequence {

  /** Construct the sequence. */
  public A024342() {
    super(0, 4, "tan(x)*tanh(x)");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 2);
  }
}
