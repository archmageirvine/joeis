package irvine.oeis.a003;

import irvine.oeis.gf.EgfSequence;

/**
 * A003712 Expansion of e.g.f. sin(sin(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A003712 extends EgfSequence {

  /** Construct the sequence. */
  public A003712() {
    super(0, 2, "sin(sin(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 1);
  }
}
