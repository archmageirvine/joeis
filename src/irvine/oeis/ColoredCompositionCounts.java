package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Count colored compositions with different color patterns on all parts.
 * @author Gregory Morse
 */
public final class ColoredCompositionCounts {

  /** Permitted color patterns within one part. */
  public enum Colors {
    /** All words over the palette. */
    WORD,
    /** Weakly increasing color words. */
    WEAK,
    /** Strictly increasing color words. */
    STRICT
  }

  private final Colors mColors;
  private final boolean mSortEqual;
  private final List<Z[]> mTotals = new ArrayList<>();

  /**
   * Construct a counter.
   * @param colors allowed part patterns
   * @param sortEqual whether equal-sized parts must follow color-pattern order
   */
  public ColoredCompositionCounts(final Colors colors, final boolean sortEqual) {
    mColors = colors;
    mSortEqual = sortEqual;
  }

  private Z patterns(final int palette, final int size) {
    switch (mColors) {
      case STRICT:
        return Binomial.binomial(palette, size);
      case WEAK:
        return Binomial.binomial((long) palette + size - 1, size);
      default:
        return Z.valueOf(palette).pow(size);
    }
  }

  private int lengthBound(final int limit, final int palette) {
    int weight = 0;
    int count = 0;
    for (int size = 1; size <= limit - weight; ++size) {
      final int max = (limit - weight) / size;
      final int copies = patterns(palette, size).min(Z.valueOf(max)).intValueExact();
      weight += size * copies;
      count += copies;
    }
    return count;
  }

  private Z[] counts(final int limit, final int palette) {
    final Z[] counts = new Z[limit + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    if (palette == 0) {
      return counts;
    }
    final int weightLimit = mColors == Colors.STRICT ? columnEnd(palette).min(Z.valueOf(limit)).intValueExact() : limit;
    final int maxLen = lengthBound(weightLimit, palette);
    final Z[][] ways = new Z[weightLimit + 1][maxLen + 1];
    final Z[][] insertions = new Z[mSortEqual ? maxLen + 1 : 0][];
    for (int k = 0; k < insertions.length; ++k) {
      insertions[k] = new Z[k + 1];
      insertions[k][0] = Z.ONE;
      for (int r = 1; r <= k; ++r) {
        insertions[k][r] = Binomial.binomial(k, r);
      }
    }
    ways[0][0] = Z.ONE;
    int usedWeight = 0;
    int usedParts = 0;
    final int sizeLimit = mColors == Colors.STRICT ? Math.min(weightLimit, palette) : weightLimit;
    // Work from long parts down: at this step an existing part has size
    // at least size+1, so only a short prefix of each length row is live.
    for (int size = sizeLimit; size >= 2; --size) {
      final Z choices = patterns(palette, size);
      final int max = choices.min(Z.valueOf(weightLimit / size)).intValueExact();
      final Z[] choose = new Z[max + 1];
      for (int r = 1; r <= max; ++r) {
        choose[r] = Binomial.binomial(choices, r);
      }
      final Z[][] orderedFactors = mSortEqual ? new Z[maxLen][] : null;
      if (mSortEqual) {
        for (int k = 0; k < maxLen; ++k) {
          orderedFactors[k] = new Z[Math.min(max, maxLen - k) + 1];
          for (int r = 1; r < orderedFactors[k].length; ++r) {
            orderedFactors[k][r] = choose[r].multiply(insertions[k + r][r]);
          }
        }
      }
      for (int w = Math.min(usedWeight, weightLimit - size); w >= 0; --w) {
        final int maxCopies = Math.min(max, (weightLimit - w) / size);
        for (int k = 0; k <= Math.min(Math.min(w / (size + 1), usedParts), maxLen - 1); ++k) {
          if (ways[w][k] != null) {
            for (int r = 1; r <= Math.min(maxCopies, maxLen - k); ++r) {
              final Z factor = mSortEqual ? orderedFactors[k][r] : choose[r];
              final Z v = ways[w][k].multiply(factor);
              final Z old = ways[w + r * size][k + r];
              ways[w + r * size][k + r] = old == null ? v : old.add(v);
            }
          }
        }
      }
      usedWeight = Math.min(weightLimit, usedWeight + size * max);
      usedParts = Math.min(maxLen, usedParts + max);
    }
    // Singletons are the last weight layer. Accumulate the requested
    // counts directly, without materializing another table by length.
    final int maxSingles = Math.min(weightLimit, palette);
    final Z[][] singles = new Z[Math.min(maxLen, weightLimit / 2) + 1][];
    for (int l = 0; l < singles.length; ++l) {
      singles[l] = new Z[Math.min(maxSingles, maxLen - l) + 1];
      for (int r = 0; r < singles[l].length; ++r) {
        final Z order = mSortEqual ? insertions[l + r][r] : Functions.FACTORIAL.z(l + r);
        singles[l][r] = Binomial.binomial(palette, r).multiply(order);
      }
    }
    counts[0] = Z.ZERO;
    for (int w = 0; w <= weightLimit; ++w) {
      for (int l = 0; l <= Math.min(w / 2, maxLen); ++l) {
        if (ways[w][l] != null) {
          for (int r = 0; r < singles[l].length && w + r <= weightLimit; ++r) {
            counts[w + r] = counts[w + r].add(ways[w][l].multiply(singles[l][r]));
          }
        }
      }
    }
    return counts;
  }

  private Z unrestricted(final int n, final int palette) {
    while (mTotals.size() <= palette) {
      mTotals.add(null);
    }
    Z[] row = mTotals.get(palette);
    if (row == null || row.length <= n) {
      // For a small palette of arbitrary words, later weights already
      // have many patterns. Keep their coefficient batches modest.
      final int extra = mColors == Colors.WORD && palette <= 2 ? 23 : Math.max(23, n / 4);
      row = counts(n + extra, palette);
      mTotals.set(palette, row);
    }
    return row[n];
  }

  /**
   * Count colored compositions using every color.
   * @param n total weight
   * @param k palette size
   * @return count of colored compositions
   */
  public Z get(final int n, final int k) {
    if (k > n || (mColors == Colors.STRICT && n > 0 && columnEnd(k).compareTo(n) < 0)) {
      return Z.ZERO;
    }
    Z count = Z.ZERO;
    final int lo = mColors == Colors.STRICT ? firstColumn(n) : 0;
    for (int palette = lo; palette <= k; ++palette) {
      count = count.signedAdd(((k - palette) & 1) == 0,
        Binomial.binomial(k, palette).multiply(unrestricted(n, palette)));
    }
    return count;
  }

  /**
   * Count colored compositions using an initial interval of the palette.
   * @param n total weight
   * @param weighted weight each composition by the number of colors used
   * @return ordinary or weighted count
   */
  public Z sum(final int n, final boolean weighted) {
    Z total = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      final Z count = get(n, k);
      total = total.add(weighted ? count.multiply(k) : count);
    }
    return total;
  }

  /**
   * Largest weight possible for strict color words of a fixed palette.
   * @param k palette size
   * @return largest weight
   */
  public static Z columnEnd(final int k) {
    return k == 0 ? Z.ZERO : Z.valueOf(k).shiftLeft(k - 1);
  }

  /**
   * Smallest palette permitting the given weight with strict color words.
   * @param n total weight
   * @return smallest palette size
   */
  public static int firstColumn(final int n) {
    int k = 0;
    while (columnEnd(k).compareTo(n) < 0) {
      ++k;
    }
    return k;
  }

  /**
   * Count distinct strictly increasing parts over all weights using all colors.
   * @param k palette size
   * @return count of ordered selections covering the palette
   */
  public static Z allWeights(final int k) {
    Z total = Z.ZERO;
    for (int p = 0; p <= k; ++p) {
      final Z last = Z.ONE.shiftLeft(p).subtract(1);
      Z count = Z.ONE;
      for (Z i = Z.ONE; i.compareTo(last) <= 0; i = i.add(1)) {
        count = count.multiply(i).add(1);
      }
      total = total.signedAdd(((k - p) & 1) == 0, Binomial.binomial(k, p).multiply(count));
    }
    return total;
  }
}
