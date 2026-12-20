package irvine.oeis.a024;

import irvine.oeis.gf.EgfSequence;

/**
 * A024343 Expansion of e.g.f. sin(x^2) in powers of x^(4*n + 2).
 * @author Sean A. Irvine
 */
public class A024343 extends EgfSequence {

  /** Construct the sequence. */
  public A024343() {
    super(0, 4, "sin(x^2)");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 2);
  }
}
