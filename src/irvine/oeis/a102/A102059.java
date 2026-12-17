package irvine.oeis.a102;

import irvine.oeis.gf.EgfSequence;

/**
 * A102059 Expansion of e.g.f. cos(arctanh(x)), even powers only.
 * @author Georg Fischer
 */
public class A102059 extends EgfSequence {

  /** Construct the sequence. */
  public A102059() {
    super(1, 2, "cos(atanh(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return 2 * (n - 1);
  }
}
