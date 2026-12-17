package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296678 Expansion of e.g.f. arctanh(arcsin(x)) (odd powers only).
 * @author Georg Fischer
 */
public class A296678 extends EgfSequence {

  /** Construct the sequence. */
  public A296678() {
    super(0, 2, "atanh(asin(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 1;
  }
}
