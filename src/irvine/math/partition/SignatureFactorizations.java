package irvine.math.partition;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts multiplicative partitions directly from prime exponents.
 * @author Gregory Morse
 */
public final class SignatureFactorizations {

  private final boolean mDistinct;
  private final Map<List<Integer>, Z> mCache = new HashMap<>();
  private final Map<Integer, Z> mWeights = new HashMap<>();

  /**
   * Choose whether the factors in a factorization must be distinct.
   * @param distinct true if factors may not repeat
   */
  public SignatureFactorizations(final boolean distinct) {
    mDistinct = distinct;
    mCache.put(List.of(), Z.ONE);
  }

  // Apply the total-degree derivation to the multivariate product with one
  // factor (1-x^v)^(-1), or (1+x^v) in the distinct case, for each v != 0.
  private Z weightedSum(final int[] e, final int[] remaining, final int i, final int gcd, final int degree) {
    if (i == e.length) {
      if (gcd == 0) {
        return Z.ZERO;
      }
      // The alternating divisor sum for distinct factors is sigma(oddpart(gcd)).
      final int g = mDistinct ? gcd >>> Integer.numberOfTrailingZeros(gcd) : gcd;
      return count(remaining).multiply(mWeights.computeIfAbsent(g, Functions.SIGMA1::z)).multiply(degree / gcd);
    }
    Z total = Z.ZERO;
    for (int used = 0; used <= e[i]; ++used) {
      remaining[i] = e[i] - used;
      total = total.add(weightedSum(e, remaining, i + 1, Functions.GCD.i(gcd, used), degree + used));
    }
    return total;
  }

  /**
   * Count factorizations using factors greater than one.
   * @param exponents nonnegative prime exponents in any order
   * @return the number of unordered factorizations
   */
  public Z count(final int... exponents) {
    final List<Integer> key = Arrays.stream(exponents).filter(e -> e > 0).sorted().boxed().collect(Collectors.toList());
    final Z known = mCache.get(key);
    if (known != null) {
      return known;
    }
    final int[] e = key.stream().mapToInt(Integer::intValue).toArray();
    final Z value = weightedSum(e, new int[e.length], 0, 0, 0).divide(Arrays.stream(e).sum());
    mCache.put(key, value);
    return value;
  }
}
