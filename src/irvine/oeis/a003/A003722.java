package irvine.oeis.a003;

import irvine.oeis.gf.EgfSequence;

/**
 * A003722 Expansion of e.g.f. sin(sinh(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A003722 extends EgfSequence {

  /** Construct the sequence. */
  public A003722() {
    super(0, 2, "sin(sinh(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 1;
  }
}
