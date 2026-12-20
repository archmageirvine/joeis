package irvine.oeis.a004;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A004003 Number of domino tilings (or dimer coverings) of a 2n X 2n square.
 * @author Sean A. Irvine
 */
public class A004003 extends CachedSequence {

  /** Construct the sequence. */
  public A004003() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    final CR[] cos2 = new CR[n];
    for (int k = 0; k < n; ++k) {
      final CR cos = CR.PI.multiply(k + 1).divide(CR.valueOf(2L * n + 1)).cos();
      cos2[k] = cos.multiply(cos);
    }
    CR prod = CR.ONE;
    for (int j = 0; j < n; ++j) {
      prod = prod.multiply(cos2[j].shiftLeft(1));
      for (int k = 0; k < j; ++k) {
        final CR t = cos2[j].add(cos2[k]);
        prod = prod.multiply(t.multiply(t));
      }
    }
    return prod.shiftLeft(2 * n * n).round();
  }
}
