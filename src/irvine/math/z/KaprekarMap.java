package irvine.math.z;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import irvine.math.function.Functions;

/**
 * Iteration of the Kaprekar map without padding between steps.
 * @author Gregory Morse
 */
public final class KaprekarMap {

  // Limit the working arrays, not the domain of the search.
  private static final int RANK_LIMIT = 256000000;

  private KaprekarMap() {
  }

  private static void differences(final int[] counts, final int[] diff) {
    int lo = 0;
    int hi = counts.length - 1;
    for (int j = 0; j < diff.length; ++j) {
      while (counts[lo] == 0) {
        ++lo;
      }
      while (counts[hi] == 0) {
        --hi;
      }
      diff[j] = hi - lo;
      --counts[lo];
      --counts[hi];
    }
  }

  // Subtract the ascending digits from the descending digits, with borrowing.
  private static void subtract(final int base, final int[] diff, final int[] digits) {
    final int pairs = diff.length;
    int borrow = 0;
    for (int j = digits.length - 1; j >= 0; --j) {
      final int k = digits.length - 1 - j;
      final int value = (k < pairs ? -diff[k] : j < pairs ? diff[j] : 0) - borrow;
      borrow = value < 0 ? 1 : 0;
      digits[j] = value + base * borrow;
    }
  }

  private static Z value(final int base, final int[] digits) {
    final StringBuilder s = new StringBuilder(digits.length);
    for (final int digit : digits) {
      s.append(Character.forDigit(digit, base));
    }
    return new Z(s, base);
  }

  /**
   * Apply the Kaprekar map to a nonnegative integer.
   * @param base radix
   * @param n input
   * @return the difference of the sorted numerals
   */
  public static Z step(final int base, final Z n) {
    if (base == 10) {
      return Functions.KAPREKAR.z(n);
    }
    final String s = n.toString(base);
    final int[] counts = new int[base];
    for (int j = 0; j < s.length(); ++j) {
      ++counts[Character.digit(s.charAt(j), base)];
    }
    final int[] diff = new int[s.length() / 2];
    final int[] digits = new int[s.length()];
    differences(counts, diff);
    subtract(base, diff, digits);
    return value(base, digits);
  }

  /**
   * Follow an orbit until the first repeated value.
   * @param base radix
   * @param n starting value
   * @return transient values followed by one copy of the cycle
   */
  public static List<Z> orbit(final int base, final Z n) {
    final List<Z> orbit = new ArrayList<>();
    final Set<Z> seen = new HashSet<>();
    for (Z t = n; seen.add(t); t = step(base, t)) {
      orbit.add(t);
    }
    return orbit;
  }

  /**
   * Length of the transient part of an orbit.
   * @param base radix
   * @param orbit values through the last nonrepeated term
   * @return length before entering the cycle
   */
  public static int preperiod(final int base, final List<Z> orbit) {
    return orbit.indexOf(step(base, orbit.get(orbit.size() - 1)));
  }

  /**
   * Least value eventually visited from a given start.
   * @param base radix
   * @param n starting value
   * @return least member of the eventual cycle
   */
  public static Z minimum(final int base, final Z n) {
    final List<Z> orbit = orbit(base, n);
    return Collections.min(orbit.subList(preperiod(base, orbit), orbit.size()));
  }

  /**
   * Length of the eventual cycle.
   * @param base radix
   * @param n starting value
   * @return period
   */
  public static int period(final int base, final Z n) {
    final List<Z> orbit = orbit(base, n);
    return orbit.size() - preperiod(base, orbit);
  }

  // A nonincreasing difference vector is a multiset of digits from base options.
  // Reverse it and add 0,1,...,pairs-1 to get a strictly increasing combination.
  private static final class Signatures {
    private final int[][] mChoose;
    private final int mBase;
    private final int mPairs;

    private Signatures(final int base, final int pairs) {
      mBase = base;
      mPairs = pairs;
      mChoose = new int[pairs + base][base];
      for (int n = 0; n < mChoose.length; ++n) {
        mChoose[n][0] = 1;
        for (int k = 1; k < base && k <= n; ++k) {
          mChoose[n][k] = Math.min(RANK_LIMIT + 1, mChoose[n - 1][k - 1] + mChoose[n - 1][k]);
        }
      }
    }

    private int size() {
      return mChoose[mPairs + mBase - 1][mBase - 1];
    }

    private int rank(final int[] counts) {
      int rank = 0;
      int left = mPairs;
      int lo = 0;
      int hi = mBase - 1;
      while (left > 0) {
        while (counts[lo] == 0) {
          ++lo;
        }
        while (counts[hi] == 0) {
          --hi;
        }
        if (lo == hi) {
          break;
        }
        final int d = hi - lo;
        final int run = Math.min(left, Math.min(counts[lo], counts[hi]));
        // Sum the consecutive combinadic rank contributions of this run.
        rank += mChoose[d + left][d] - mChoose[d + left - run][d];
        counts[lo] -= run;
        counts[hi] -= run;
        left -= run;
      }
      return rank;
    }

    private void unrank(final int rank, final int[] diff) {
      int r = rank;
      int d = mBase - 1;
      for (int j = mPairs - 1; j >= 0; --j) {
        while (d > 0 && mChoose[d + j][d - 1] > r) {
          --d;
        }
        diff[mPairs - 1 - j] = d;
        if (d > 0) {
          r -= mChoose[d + j][d - 1];
        }
      }
    }
  }

  // Start only from signatures that can occur after an application of the map.
  // In the output, each positive d contributes digits d and base-1-d,
  // except that the largest low-side digit contribution uses base-d
  // for the first subtraction, and the least positive high-side d loses one.
  // Thus within each choice of extrema we need only totals of complementary pairs.
  private static final class ImageCycles {
    private final int mBase;
    private final int mWidth;
    private final Signatures mSignatures;
    private final int[] mCounts;
    private final int[] mImage;
    private final int[] mDiff;
    private final int[] mDigits;
    private final int[] mGroups;
    private final BitSet mSeen;
    private final List<Integer> mPath = new ArrayList<>();
    private final List<List<Z>> mCycles = new ArrayList<>();

    private ImageCycles(final int base, final int width, final Signatures signatures) {
      mBase = base;
      mWidth = width;
      mSignatures = signatures;
      mCounts = new int[base];
      mImage = new int[base];
      mDiff = new int[width / 2];
      mDigits = new int[width];
      mGroups = new int[(base + 1) / 2];
      mSeen = new BitSet();
    }

    private void walk(final int start) {
      if (mSeen.get(start)) {
        return;
      }
      mPath.clear();
      int t = start;
      while (!mSeen.get(t)) {
        mSeen.set(t);
        mPath.add(t);
        mSignatures.unrank(t, mDiff);
        subtract(mBase, mDiff, mDigits);
        if (mDigits[0] == 0) {
          return; // It cannot return to this digit width.
        }
        Arrays.fill(mImage, 0);
        for (final int digit : mDigits) {
          ++mImage[digit];
        }
        t = mSignatures.rank(mImage);
      }
      final int first = mPath.indexOf(t);
      if (first >= 0) {
        final List<Z> cycle = new ArrayList<>();
        for (int j = first; j < mPath.size(); ++j) {
          mSignatures.unrank(mPath.get(j), mDiff);
          subtract(mBase, mDiff, mDigits);
          cycle.add(value(mBase, mDigits));
        }
        mCycles.add(cycle);
      }
    }

    private void images(final int j, final int groups, final int left, final int min, final int max) {
      if (j == groups) {
        final int top = mBase - 1;
        System.arraycopy(mCounts, 0, mImage, 0, mBase);
        mImage[top] += 2 * left + mWidth % 2;
        --mImage[min];
        ++mImage[min - 1];
        --mImage[top - max];
        ++mImage[mBase - max];
        walk(mSignatures.rank(mImage));
      } else {
        final int g = mGroups[j];
        final int h = mBase - 1 - g;
        for (int extra = 0; extra <= left; ++extra) {
          images(j + 1, groups, left - extra, min, max);
          ++mCounts[g];
          ++mCounts[h];
        }
        mCounts[g] -= left + 1;
        mCounts[h] -= left + 1;
      }
    }

    private List<List<Z>> cycles() {
      for (int min = 1; min < mBase; ++min) {
        for (int max = min; max < mBase; ++max) {
          int groups = 0;
          for (int g = 0; g < mGroups.length; ++g) {
            final int h = mBase - 1 - g;
            if ((g >= min && g <= max) || (h >= min && h <= max)) {
              mGroups[groups++] = g;
            }
          }
          Arrays.fill(mCounts, 0);
          ++mCounts[min];
          ++mCounts[mBase - 1 - min];
          int left = mDiff.length - 1;
          if (min != max) {
            ++mCounts[max];
            ++mCounts[mBase - 1 - max];
            --left;
          }
          images(0, groups, left, min, max);
        }
      }
      return mCycles;
    }
  }

  private static List<List<Z>> sparseCycles(final int base, final int width) {
    final Map<Z, List<Z>> cycles = new TreeMap<>();
    final int[] diff = new int[width / 2];
    final int[] digits = new int[width];
    while (true) {
      subtract(base, diff, digits);
      if (digits[0] != 0) {
        final List<Z> orbit = orbit(base, value(base, digits));
        final List<Z> cycle = orbit.subList(preperiod(base, orbit), orbit.size());
        final Z min = Collections.min(cycle);
        if (min.toString(base).length() == width) {
          cycles.putIfAbsent(min, new ArrayList<>(cycle));
        }
      }
      int k = diff.length - 1;
      while (k >= 0 && diff[k] == (k > 0 ? diff[k - 1] : base - 1)) {
        --k;
      }
      if (k < 0) {
        return new ArrayList<>(cycles.values());
      }
      ++diff[k];
      Arrays.fill(diff, k + 1, diff.length, 0);
    }
  }

  /**
   * Enumerate all cycles of a specified digit width, including fixed points.
   * @param base radix
   * @param width number of digits (zero has one digit)
   * @return the cycles
   */
  public static List<List<Z>> cycles(final int base, final int width) {
    if (width <= 1) {
      return Collections.singletonList(Collections.singletonList(Z.ZERO));
    }
    final Signatures signatures = new Signatures(base, width / 2);
    // Each signature is realizable by taking its upper digits together with zeros.
    // Its image determines the next signature. Width cannot increase.
    // The cyclic quotient states are in bijection with cyclic numerals via their images.
    return signatures.size() <= RANK_LIMIT ? new ImageCycles(base, width, signatures).cycles() : sparseCycles(base, width);
  }
}
