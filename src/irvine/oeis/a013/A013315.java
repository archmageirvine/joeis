package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013315 Expansion of e.g.f.: sinh(exp(x)-cos(x))=x+2/2!*x^2+2/3!*x^3+12/4!*x^4+72/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013315 extends EgfSequence {

  /** Construct the sequence. */
  public A013315() {
    super(1, "sinh(exp(x)-cos(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return n - 1;
  }
}
