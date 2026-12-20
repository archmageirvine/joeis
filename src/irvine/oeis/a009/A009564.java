package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009564 E.g.f. sin(x^2)/2, coefficients of x^(4*n + 2).
 * @author Sean A. Irvine
 */
public class A009564 extends EgfSequence {

  /** Construct the sequence. */
  public A009564() {
    super(0, 4, "sin(x^2)/2");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 2);
  }
}
