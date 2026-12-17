package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296679 Expansion of e.g.f. arcsinh(arctanh(x)) (odd powers only).
 * @author Georg Fischer
 */
public class A296679 extends EgfSequence {

  /** Construct the sequence. */
  public A296679() {
    super(0, 2, "asinh(atanh(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 1;
  }
}
