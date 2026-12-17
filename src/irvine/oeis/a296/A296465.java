package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296465 Expansion of e.g.f. arctanh(arctanh(x)) (odd powers only).
 * @author Georg Fischer
 */
public class A296465 extends EgfSequence {

  /** Construct the sequence. */
  public A296465() {
    super(0, 2, "atanh(atanh(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 1;
  }
}
