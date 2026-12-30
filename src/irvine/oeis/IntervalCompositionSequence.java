package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Compositions whose set of parts is an interval.
 * @author Gregory Morse
 */
public class IntervalCompositionSequence extends AbstractSequence {

  /** Conditions or statistics on the words. */
  public enum Mode {
    /** Consecutive parts differ. */
    CARLITZ,
    /** All j colors of each part j occur. */
    COLORED,
    /** Total number of equal adjacent pairs. */
    PAIRS
  }

  private final Mode mMode;
  private final boolean mInitial;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param initial require the least part to be one
   * @param mode counting rule
   */
  protected IntervalCompositionSequence(final int offset, final boolean initial, final Mode mode) {
    super(offset);
    mN = offset - 1;
    mInitial = initial;
    mMode = mode;
  }

  private Z words(final int lo, final int[] alphabet) {
    final Z[] counts = new Z[mN + 1];
    final Z[] pairs = new Z[mN + 1];
    Arrays.fill(counts, Z.ZERO);
    Arrays.fill(pairs, Z.ZERO);
    counts[0] = Z.ONE;
    for (int n = 1; n <= mN; ++n) {
      for (int j = lo; j < alphabet.length && j <= n; ++j) {
        if (alphabet[j] != 0) {
          if (mMode == Mode.CARLITZ) {
            // The contribution of letter j to the denominator is x^j/(1+x^j).
            for (int k = n - j; k >= 0; k -= 2 * j) {
              counts[n] = counts[n].add(counts[k]);
              if (k >= j) {
                counts[n] = counts[n].subtract(counts[k - j]);
              }
            }
          } else {
            counts[n] = counts[n].add(counts[n - j].multiply(alphabet[j]));
            if (mMode == Mode.PAIRS) {
              pairs[n] = pairs[n].add(pairs[n - j]);
              if (n >= 2 * j) {
                pairs[n] = pairs[n].add(counts[n - 2 * j]);
              }
            }
          }
        }
      }
    }
    return mMode == Mode.PAIRS ? pairs[mN] : counts[mN];
  }

  private Z include(final int lo, final int j, final int[] alphabet) {
    if (j == alphabet.length) {
      return words(lo, alphabet);
    }
    final int colors = mMode == Mode.COLORED ? j : 1;
    Z sum = Z.ZERO;
    for (int k = 0; k <= colors; ++k) {
      alphabet[j] = k;
      final Z t = include(lo, j + 1, alphabet).multiply(Binomial.binomial(colors, k));
      sum = ((colors - k) & 1) == 0 ? sum.add(t) : sum.subtract(t);
    }
    return sum;
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int lo = 1; lo <= (mInitial ? 1 : mN); ++lo) {
      long weight = 0;
      for (int hi = lo; hi <= mN; ++hi) {
        weight += mMode == Mode.COLORED ? (long) hi * hi : hi;
        if (weight > mN) {
          break;
        }
        sum = sum.add(include(lo, lo, new int[hi + 1]));
      }
    }
    return sum;
  }
}
