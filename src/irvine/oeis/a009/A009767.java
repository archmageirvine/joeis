package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009767 Expansion of e.g.f. tan(x^2)/2 in odd powers of x^2.
 * @author Sean A. Irvine
 */
public class A009767 extends EgfSequence {

  /** Construct the sequence. */
  public A009767() {
    super(0, 4, "tan(x^2)/2");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 2);
  }
}
