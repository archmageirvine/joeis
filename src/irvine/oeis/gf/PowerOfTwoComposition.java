package irvine.oeis.gf;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.Pair;

/**
 * Ordered sums of n powers of two with total 2^n+n-k.
 * @author Gregory Morse
 */
public class PowerOfTwoComposition extends LambdaSequence {
  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param k deficit in the total
   * @param normalized whether to divide by binomial(n,k)
   */
  protected PowerOfTwoComposition(final int offset, final int k, final boolean normalized) {
    super(offset, n -> {
      final int parts = Math.toIntExact(n);
      final Z count = count(Z.ONE.shiftLeft(parts).add(n - k), parts, new HashMap<>());
      return normalized ? count.divide(Binomial.binomial(parts, k)) : count;
    });
  }

  private static Z count(final Z sum, final int parts, final Map<Pair<Z, Integer>, Z> cache) {
    if (sum.compareTo(parts) < 0 || sum.bitCount() > parts || (parts == 0 && !sum.isZero())) {
      return Z.ZERO;
    }
    if (sum.equals(Z.valueOf(parts))) {
      return Z.ONE;
    }
    final Pair<Z, Integer> key = new Pair<>(sum, parts);
    final Z old = cache.get(key);
    if (old != null) {
      return old;
    }
    Z value = Z.ZERO;
    // Choose the positions occupied by ones. All other terms are even.
    for (int ones = sum.isOdd() ? 1 : 0; ones <= parts; ones += 2) {
      value = value.add(Binomial.binomial(parts, ones).multiply(count(sum.subtract(ones).divide2(), parts - ones, cache)));
    }
    cache.put(key, value);
    return value;
  }
}
