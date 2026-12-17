package irvine.oeis.a102;

import irvine.oeis.gf.EgfSequence;

/**
 * A102060 Expansion of e.g.f. tan(arcsinh(x)) = cot(arccosh(x)).
 * @author Georg Fischer
 */
public class A102060 extends EgfSequence {

  /** Construct the sequence. */
  public A102060() {
    super(1, 2, "tan(asinh(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return 2 * n - 1;
  }
}
