package irvine.oeis;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.factor.util.FactorUtils;
import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;

/**
 * Pairs of multiplicative partitions subject to cross-divisibility restrictions.
 * @author Gregory Morse
 */
public class FactorizationPairs extends Sequence1 implements DirectSequence {

  private final Map<Z, Z> mCache = new HashMap<>();
  private final boolean mProper;
  private final boolean mUnordered;
  private long mN = 0;

  /**
   * Construct the sequence.
   * @param proper ignore equal factors when testing divisibility
   * @param unordered test both directions and count unordered pairs of distinct partitions
   */
  protected FactorizationPairs(final boolean proper, final boolean unordered) {
    mProper = proper;
    mUnordered = unordered;
  }

  private boolean allowed(final List<Z> parts, final Z d) {
    for (final Z x : parts) {
      if ((!mProper || !x.equals(d)) && (x.mod(d).isZero() || (mUnordered && d.mod(x).isZero()))) {
        return false;
      }
    }
    return true;
  }

  private Z count(final Z n) {
    final Z total = FactorizationProfile.sum(n, parts -> {
      final Z choices = new RestrictedFactorizationSequence(d -> allowed(parts, d), false).a(n);
      // An admissible diagonal pair has no distinct partner to swap with.
      return mUnordered && parts.stream().allMatch(d -> allowed(parts, d)) ? choices.subtract(1) : choices;
    });
    return mUnordered ? total.divide2() : total;
  }

  @Override
  public Z a(final Z n) {
    // Relabeling primes preserves all divisibility relations.
    return mCache.computeIfAbsent(FactorUtils.leastPrimeSignature(n), this::count);
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
