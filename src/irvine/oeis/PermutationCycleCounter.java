package irvine.oeis;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntBinaryOperator;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts permutations with restrictions on cycle length multiplicities.
 * @author Gregory Morse
 */
public final class PermutationCycleCounter {

  private final List<Z[]> mPlain = new ArrayList<>();
  private final List<Z[]> mMarked = new ArrayList<>();
  private final List<List<Z>> mWeights = new ArrayList<>();
  private final IntBinaryOperator mMultiplicity;
  private final boolean mTrackMark;
  private final int mUnit;

  /**
   * Classify each pair (cycle length, multiplicity) as forbidden (-1), allowed (0), or marked (1).
   * @param multiplicity cycle multiplicity rule
   * @param trackMark whether to return permutations containing exactly one marked cycle size
   */
  public PermutationCycleCounter(final IntBinaryOperator multiplicity, final boolean trackMark) {
    this(multiplicity, trackMark, 1);
  }

  private PermutationCycleCounter(final IntBinaryOperator multiplicity, final boolean trackMark, final int unit) {
    mMultiplicity = multiplicity;
    mTrackMark = trackMark;
    mUnit = unit;
  }

  /**
   * Create a counter with each occurring cycle length having exactly the given multiplicity.
   * @param multiplicity common positive multiplicity
   * @return the counter
   */
  public static PermutationCycleCounter uniform(final int multiplicity) {
    return new PermutationCycleCounter((k, m) -> m == multiplicity ? 0 : -1, false, multiplicity);
  }

  private static Z get(final List<Z[]> table, final int n, final int k) {
    return table.get(n)[Math.min(n, k)];
  }

  private Z weight(final int length, final int count) {
    final List<Z> list = mWeights.get(length - 1);
    for (int j = list.size(); j <= count; ++j) {
      list.add(monoCycleCount(j * length, length));
    }
    return list.get(count);
  }

  private void append() {
    final int n = mPlain.size();
    final int labels = n * mUnit;
    final Z[] plain = new Z[n + 1];
    final Z[] marked = mTrackMark ? new Z[n + 1] : null;
    plain[0] = n == 0 ? Z.ONE : Z.ZERO;
    if (mTrackMark) {
      marked[0] = Z.ZERO;
    }
    if (n > 0) {
      mWeights.add(new ArrayList<>(List.of(Z.ONE)));
    }
    for (int k = 1; k <= n; ++k) {
      Z unmarkedCount = plain[k - 1];
      Z markedCount = mTrackMark ? marked[k - 1] : Z.ZERO;
      final int max = mUnit == 1 ? labels / k : Math.min(mUnit, labels / k);
      for (int j = mUnit; j <= max; j += mUnit) {
        final int type = mMultiplicity.applyAsInt(k, j);
        if (type >= 0) {
          final int used = j * k;
          final int remaining = n - used / mUnit;
          final Z ways = Binomial.binomial(labels, used).multiply(weight(k, j));
          if (type == 0) {
            unmarkedCount = unmarkedCount.add(ways.multiply(get(mPlain, remaining, k - 1)));
            if (mTrackMark) {
              markedCount = markedCount.add(ways.multiply(get(mMarked, remaining, k - 1)));
            }
          } else {
            markedCount = markedCount.add(ways.multiply(get(mPlain, remaining, k - 1)));
          }
        }
      }
      plain[k] = unmarkedCount;
      if (mTrackMark) {
        marked[k] = markedCount;
      }
    }
    mPlain.add(plain);
    if (mTrackMark) {
      mMarked.add(marked);
    }
  }

  /**
   * Count permutations on the given number of labels.
   * @param size number of labels
   * @return number of permutations
   */
  public Z count(final int size) {
    if (size % mUnit != 0) {
      return Z.ZERO;
    }
    final int n = size / mUnit;
    while (mPlain.size() <= n) {
      append();
    }
    return get(mTrackMark ? mMarked : mPlain, n, n);
  }

  /**
   * Count permutations made entirely of cycles of one length.
   * @param n number of labels
   * @param length cycle length
   * @return the count
   */
  public static Z monoCycleCount(final int n, final int length) {
    if (n % length != 0) {
      return Z.ZERO;
    }
    final int multiplicity = n / length;
    return Functions.FACTORIAL.z(n).divide(Z.valueOf(length).pow(multiplicity).multiply(Functions.FACTORIAL.z(multiplicity)));
  }

  /**
   * Count permutations without any cycle of the specified length.
   * @param n number of labels
   * @param length excluded cycle length
   * @return the count
   */
  public static Z withoutLength(final int n, final int length) {
    final Z factorial = Functions.FACTORIAL.z(n);
    Z result = factorial;
    Z denominator = Z.ONE;
    for (int j = 1; j <= n / length; ++j) {
      denominator = denominator.multiply((long) j * length);
      final Z count = factorial.divide(denominator);
      result = (j & 1) == 0 ? result.add(count) : result.subtract(count);
    }
    return result;
  }

  /**
   * Count permutations allowing only, or forbidding, multiples of a length.
   * @param n number of labels
   * @param length length divisor
   * @param allow whether multiples are the only allowed lengths
   * @return the count
   */
  public static Z multiples(final int n, final int length, final boolean allow) {
    if (allow && n % length != 0) {
      return Z.ZERO;
    }
    // The generating functions are (1-x^length)^(-1/length) and
    // (1-x^length)^(1/length)/(1-x), respectively.
    final int m = n / length;
    Z numerator = Functions.FACTORIAL.z(n);
    for (int j = 0; j < m; ++j) {
      numerator = numerator.multiply(allow ? 1L + (long) j * length : (long) (j + 1) * length - 1);
    }
    return numerator.divide(Functions.FACTORIAL.z(m).multiply(Z.valueOf(length).pow(m)));
  }
}
