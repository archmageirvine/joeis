package irvine.oeis.a003;

import irvine.oeis.gf.EgfSequence;

/**
 * A003721 Expansion of e.g.f. tan(tanh(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A003721 extends EgfSequence {

  /** Construct the sequence. */
  public A003721() {
    super(0, 2, "tan(tanh(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 1;
  }
}
