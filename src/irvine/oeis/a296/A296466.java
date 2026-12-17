package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296466 Expansion of e.g.f. arcsinh(arcsin(x)) (odd powers only).
 * @author Georg Fischer
 */
public class A296466 extends EgfSequence {

  /** Construct the sequence. */
  public A296466() {
    super(0, 2, "asinh(asin(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 1;
  }
}
