package irvine.oeis.a003;

import irvine.oeis.gf.EgfSequence;

/**
 * A003720 Expansion of e.g.f. tan(tan(tan(x))).
 * @author Sean A. Irvine
 */
public class A003720 extends EgfSequence {

  /** Construct the sequence. */
  public A003720() {
    super(0, 2, "tan(tan(tan(x)))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 1;
  }
}
