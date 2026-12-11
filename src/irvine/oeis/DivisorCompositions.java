package irvine.oeis;

import java.util.Arrays;
import java.util.function.BiPredicate;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts compositions whose allowed parts are selected from the divisors of the total.
 * @author Gregory Morse
 */
public class DivisorCompositions extends Sequence0 {

  private final BiPredicate<Integer, Integer> mAllowed;
  private final boolean mDistinct;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param allowed whether a divisor is allowed for the given total
   * @param distinct whether all parts must be distinct
   */
  protected DivisorCompositions(final BiPredicate<Integer, Integer> allowed, final boolean distinct) {
    mAllowed = allowed;
    mDistinct = distinct;
  }

  private static Z repeated(final int n, final int[] parts) {
    if (parts.length <= 1) {
      // Each allowed part divides n.
      return Z.valueOf(parts.length);
    }
    final Z[] counts = new Z[n + 1];
    counts[0] = Z.ONE;
    for (int s = 1; s <= n; ++s) {
      Z count = Z.ZERO;
      for (final int d : parts) {
        if (d > s) {
          break;
        }
        count = count.add(counts[s - d]);
      }
      counts[s] = count;
    }
    return counts[n];
  }

  private static Z distinct(final int n, final int[] parts) {
    if (Arrays.stream(parts).asLongStream().sum() < n) {
      return Z.ZERO;
    }
    final int[] minimum = new int[parts.length + 1];
    int maxLength = 0;
    for (final int d : parts) {
      if (d > n - minimum[maxLength]) {
        break;
      }
      minimum[maxLength + 1] = minimum[maxLength] + d;
      ++maxLength;
    }
    final Z[][] sets = new Z[maxLength + 1][n + 1];
    final int[] maximum = new int[maxLength + 1];
    sets[0][0] = Z.ONE;
    int seen = 0;
    for (final int d : parts) {
      for (int k = Math.min(++seen, maxLength); k > 0; --k) {
        final int hi = Math.min(n - d, maximum[k - 1]);
        for (int s = minimum[k - 1]; s <= hi; ++s) {
          final Z count = sets[k - 1][s];
          if (count != null) {
            final Z old = sets[k][s + d];
            sets[k][s + d] = old == null ? count : old.add(count);
          }
        }
        maximum[k] = Math.max(maximum[k], hi + d);
      }
    }
    Z result = Z.ZERO;
    for (int k = 1; k <= maxLength; ++k) {
      if (sets[k][n] != null) {
        result = result.add(sets[k][n].multiply(Functions.FACTORIAL.z(k)));
      }
    }
    return result;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final int[] parts = Arrays.stream(Jaguar.factor(mN).divisorsSorted()).mapToInt(Z::intValueExact)
      .filter(d -> mAllowed.test(mN, d)).toArray();
    return mDistinct ? distinct(mN, parts) : repeated(mN, parts);
  }
}
