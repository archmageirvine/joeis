package irvine.oeis.a003;

import irvine.oeis.gf.EgfSequence;

/**
 * A003715 Expansion of e.g.f. sin(sin(sin(x))) (odd powers only).
 * @author Sean A. Irvine
 */
public class A003715 extends EgfSequence {

  /** Construct the sequence. */
  public A003715() {
    super(0, 2, "sin(sin(sin(x)))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 1;
  }
}
