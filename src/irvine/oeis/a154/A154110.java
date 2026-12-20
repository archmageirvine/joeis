package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A154110 The largest number that can be written with n characters, using positive integers, exponentiation and the factorial function.
 * @author Georg Fischer
 */
public class A154110 extends CachedSequence {

  /** Construct the sequence. */
  public A154110() {
    super(1);
  }

  @Override
  protected Z compute(final Z n) {
    // Already (9^9)! has more than Integer.MAX_VALUE bits: the last
    // half of its factors each contribute at least 27 bits.
    if (n.compareTo(Z.THREE) >= 0) {
      throw new UnsupportedOperationException();
    }
    final int k = n.intValueExact();
    Z best = Z.TEN.pow(k).subtract(1);
    // A literal, a factorial or a split into base and superscript.
    if (k > 1) {
      best = best.max(Functions.FACTORIAL.z(a(k - 1)));
      for (int j = 1; j < k; ++j) {
        best = best.max(a(j).pow(a(k - j)));
      }
    }
    return best;
  }
}
