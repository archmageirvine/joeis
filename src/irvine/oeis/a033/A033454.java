package irvine.oeis.a033;

import irvine.oeis.gf.EgfSequence;

/**
 * A033454 Reversion of e.g.f. for squares A000290.
 * @author Sean A. Irvine
 */
public class A033454 extends EgfSequence {

  /** Construct the sequence. */
  public A033454() {
    super(0, "reversion(x*(1+3*x+x^2)*exp(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 1);
  }
}
