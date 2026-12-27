package irvine.oeis.transform;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * Minimum length of a factorization into distinct terms of an increasing sequence.
 * @author Gregory Morse
 */
public class DistinctFactorProductLength extends Sequence1 {
  private final Sequence mProducts;
  private final Supplier<Sequence> mFactors;

  /**
   * Construct the sequence.
   * @param products products of distinct factors
   * @param factors increasing factors greater than one
   */
  protected DistinctFactorProductLength(final Sequence products, final Supplier<Sequence> factors) {
    mProducts = products;
    mFactors = factors;
  }

  @Override
  public Z next() {
    final Z n = mProducts.next();
    if (n == null) {
      return null;
    }
    final Map<Z, Integer> lengths = new HashMap<>();
    lengths.put(Z.ONE, 0);
    final Sequence factors = mFactors.get();
    for (Z f = factors.next(); f != null && f.compareTo(n) <= 0; f = factors.next()) {
      if (n.mod(f).isZero()) {
        final Z limit = n.divide(f);
        final Map<Z, Integer> nextLengths = new HashMap<>(lengths);
        for (final Map.Entry<Z, Integer> entry : lengths.entrySet()) {
          if (limit.mod(entry.getKey()).isZero()) {
            nextLengths.merge(f.multiply(entry.getKey()), entry.getValue() + 1, Math::min);
          }
        }
        lengths.putAll(nextLengths);
      }
    }
    return Z.valueOf(lengths.get(n));
  }
}
