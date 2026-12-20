package irvine.oeis.a092;
// manually egfsi at 2021-12-01 18:58

import irvine.oeis.gf.EgfSequence;

/**
 * A092084 Row sums of triangle A092082 (S2(7) Stirling2 generalization).
 * @author Georg Fischer
 */
public class A092084 extends EgfSequence {

  /** Construct the sequence. */
  public A092084() {
    super(0, "exp(exp(-log(1-6*x)/6)-1)");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 1);
  }
}
