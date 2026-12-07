package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;

/**
 * Count unordered factorizations into semiprimes, either with or without repetition.
 * @author Gregory Morse
 */
public class SemiprimeFactorizationSequence extends Sequence1 {

  private final boolean mDistinct;
  private final Map<List<Integer>, Z> mCache = new HashMap<>();
  private long mN = 0;

  /**
   * Construct the factorization counts.
   * @param distinct whether the semiprime factors must be distinct
   */
  protected SemiprimeFactorizationSequence(final boolean distinct) {
    mDistinct = distinct;
  }

  // Choose partners for the least remaining prime in nondecreasing order.
  private Z count(final int[] exponents, final int i, final int minPartner) {
    if (i == exponents.length) {
      return Z.ONE;
    }
    if (exponents[i] == 0) {
      return count(exponents, i + 1, i + 1);
    }
    --exponents[i];
    Z sum = Z.ZERO;
    for (int j = minPartner; j < exponents.length; ++j) {
      if (exponents[j] != 0) {
        --exponents[j];
        sum = sum.add(count(exponents, i, mDistinct ? j + 1 : j));
        ++exponents[j];
      }
    }
    ++exponents[i];
    return sum;
  }

  @Override
  public Z next() {
    final FactorSequence n = Jaguar.factor(++mN);
    final List<Integer> exponents = new ArrayList<>();
    int omega = 0;
    for (final Z p : n.toZArray()) {
      final int exponent = n.getExponent(p);
      exponents.add(exponent);
      omega += exponent;
    }
    if ((omega & 1) != 0) {
      return Z.ZERO;
    }
    Collections.sort(exponents);
    return mCache.computeIfAbsent(exponents, key -> count(key.stream().mapToInt(Integer::intValue).toArray(), 0, 0));
  }
}
