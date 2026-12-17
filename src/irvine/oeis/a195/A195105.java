package irvine.oeis.a195;

import irvine.oeis.gf.EgfSequence;

/**
 * A195105 E.g.f.: sqrt(cos(x)^6 + sin(x)^6).
 * @author Georg Fischer
 */
public class A195105 extends EgfSequence {

  /** Construct the sequence. */
  public A195105() {
    super(1, 2, "sqrt(cos(x)^6+sin(x)^6)");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return 2 * (n - 1);
  }
}
