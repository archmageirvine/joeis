package irvine.oeis.a343;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A343659 Number of maximal pairwise coprime subsets of {1..n}.
 * @author Gregory Morse
 */
public class A343659 extends Sequence1 {

  private final Map<Integer, List<Z>> mChoices = new HashMap<>();
  private final Map<Z, Z> mCache = new HashMap<>();
  private int mN = 0;
  private Z mPrimes = Z.ZERO;

  // Maximality forces 1 and covers every prime exactly once.
  // Choose the unique member containing the largest uncovered prime.
  private Z count(final Z remaining) {
    if (remaining.isZero()) {
      return Z.ONE;
    }
    final Z cached = mCache.get(remaining);
    if (cached != null) {
      return cached;
    }
    Z sum = Z.ZERO;
    for (final Z mask : mChoices.get(remaining.bitLength() - 1)) {
      if (mask.andNot(remaining).isZero()) {
        sum = sum.add(count(remaining.andNot(mask)));
      }
    }
    mCache.put(remaining, sum);
    return sum;
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    Z mask = Z.ZERO;
    for (final Z p : Jaguar.factor(mN).toZArray()) {
      mask = mask.setBit(p.intValueExact());
    }
    mChoices.computeIfAbsent(mask.bitLength() - 1, k -> new ArrayList<>()).add(mask);
    mPrimes = mPrimes.or(mask);
    mCache.clear();
    return count(mPrimes);
  }
}
