package irvine.oeis.a003;

import irvine.oeis.gf.EgfSequence;

/**
 * A003716 Expansion of e.g.f. tan(sinh(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A003716 extends EgfSequence {

  /** Construct the sequence. */
  public A003716() {
    super(0, 2, "tan(sinh(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 1;
  }
}
