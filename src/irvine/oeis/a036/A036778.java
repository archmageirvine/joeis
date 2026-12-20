package irvine.oeis.a036;

import irvine.oeis.gf.EgfSequence;

/**
 * A036778 Number of labeled rooted trees on 2n+1 nodes each node having an even number of children.
 * @author Sean A. Irvine
 */
public class A036778 extends EgfSequence {

  /** Construct the sequence. */
  public A036778() {
    super(0, 2, "reversion(x/cosh(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 1);
  }
}
