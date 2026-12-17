package irvine.oeis.a003;

import irvine.oeis.gf.EgfSequence;

/**
 * A003706 Expansion of e.g.f. sin(tan(x)), zeros omitted.
 * @author Sean A. Irvine
 */
public class A003706 extends EgfSequence {

  /** Construct the sequence. */
  public A003706() {
    super(0, 2, "sin(tan(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 1;
  }
}
