package irvine.oeis.a003;

import irvine.oeis.gf.EgfSequence;

/**
 * A003705 E.g.f. tan(sin(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A003705 extends EgfSequence {

  /** Construct the sequence. */
  public A003705() {
    super(0, 2, "tan(sin(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 1;
  }
}
