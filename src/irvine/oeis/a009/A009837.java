package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009837 Expansion of tanh(x)tan(x)/2 in powers of x^(4*n+2).
 * @author Sean A. Irvine
 */
public class A009837 extends EgfSequence {

  /** Construct the sequence. */
  public A009837() {
    super(0, 4, "tan(x)*tanh(x)/2");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 2);
  }
}
