package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.util.array.DynamicArray;

/**
 * Equal-margin matrices up to independent row and column permutations.
 * The objects acted on by column permutations are multisets of labelled row types.
 * @author Gregory Morse
 */
public final class RowMultisetMatrix {

  private RowMultisetMatrix() { }

  private static final class Vector {
    private final int[] mValues;
    private final int mHash;

    private Vector(final int[] values) {
      mValues = values;
      mHash = Arrays.hashCode(values);
    }

    @Override
    public int hashCode() {
      return mHash;
    }

    @Override
    public boolean equals(final Object other) {
      return other instanceof Vector && Arrays.equals(mValues, ((Vector) other).mValues);
    }
  }

  private static final class Rotation {
    private final int mTotal;
    private final int mPeriod;
    private final Z mWords;

    private Rotation(final int total, final int period, final Z words) {
      mTotal = total;
      mPeriod = period;
      mWords = words;
    }
  }

  private static List<Rotation> rotations(final int cycle, final int rowSum, final boolean binary) {
    final List<Rotation> profiles = new ArrayList<>();
    for (int period = 1; period <= cycle; ++period) {
      if (cycle % period != 0) {
        continue;
      }
      final int copies = cycle / period;
      for (int u = 0; u <= rowSum / copies && (!binary || u <= period); ++u) {
        Z words = Z.ZERO;
        // Invert the count of words whose rotation period divides period.
        for (int d = 1; d <= period; ++d) {
          if (period % d == 0 && u % d == 0) {
            final int mu = Functions.MOBIUS.i(d);
            if (mu != 0) {
              final Z count = binary ? Binomial.binomial(period / d, u / d)
                : Binomial.binomial((long) (u / d) + period / d - 1, period / d - 1);
              words = words.add(count.multiply(mu));
            }
          }
        }
        if (!words.isZero()) {
          profiles.add(new Rotation(u * copies, period, words));
        }
      }
    }
    return profiles;
  }

  private static void collectWeights(final int[] cycles, final List<List<Rotation>> profiles, final int[] totals,
                                     final int at, final int left, final int period, final Z rows,
                                     final Map<Vector, Z> weights) {
    if (at == cycles.length) {
      if (left == 0) {
        final int[] weight = new int[totals.length];
        for (int j = 0; j < totals.length; ++j) {
          weight[j] = Math.toIntExact((long) period * totals[j] / cycles[j]);
        }
        // Each orbit contributes its length to the Euler derivative.
        // Hence it is the number of labelled rows here, not the orbit count.
        weights.merge(new Vector(weight), rows, Z::add);
      }
    } else {
      for (final Rotation profile : profiles.get(at)) {
        if (profile.mTotal <= left) {
          totals[at] = profile.mTotal;
          final int length = Math.multiplyExact(period / Functions.GCD.i(period, profile.mPeriod), profile.mPeriod);
          collectWeights(cycles, profiles, totals, at + 1, left - profile.mTotal, length,
            rows.multiply(profile.mWords), weights);
        }
      }
    }
  }

  private static Map<Vector, Z> weights(final int[] cycles, final int rowSum, final boolean binary) {
    final List<List<Rotation>> profiles = new ArrayList<>();
    final Map<Integer, List<Rotation>> repeated = new HashMap<>();
    for (final int c : cycles) {
      profiles.add(repeated.computeIfAbsent(c, k -> rotations(k, rowSum, binary)));
    }
    final Map<Vector, Z> weights = new HashMap<>();
    collectWeights(cycles, profiles, new int[cycles.length], 0, rowSum, 1, Z.ONE, weights);
    return weights;
  }

  static Z centralizer(final int[] cycles) {
    Z result = Z.ONE;
    for (int start = 0; start < cycles.length;) {
      int end = start + 1;
      while (end < cycles.length && cycles[end] == cycles[start]) {
        ++end;
      }
      final int count = end - start;
      result = result.multiply(Z.valueOf(cycles[start]).pow(count)).multiply(Functions.FACTORIAL.z(count));
      start = end;
    }
    return result;
  }

  private static final class Step {
    private final int[] mWeight;
    private final Z mOrbits;
    private final int mHeight;

    private Step(final int[] weight, final Z multiplicity, final int height) {
      mWeight = weight;
      mOrbits = multiplicity.divide(height);
      mHeight = height;
    }
  }

  private static final class Sum {
    private long mSmall;
    private Z mLarge;

    private void add(final Z term, final Z weight) {
      if (!term.isZero()) {
        if (mLarge == null && term.bitLength() <= 63 && weight.bitLength() <= 63
          && term.longValue() <= (Long.MAX_VALUE - mSmall) / weight.longValue()) {
          mSmall += term.longValue() * weight.longValue();
        } else {
          final Z addend = weight.isOne() ? term : term.multiply(weight);
          mLarge = (mLarge == null ? Z.valueOf(mSmall) : mLarge).add(addend);
        }
      }
    }

    private Z divide(final int height) {
      return mLarge == null ? Z.valueOf(mSmall / height) : mLarge.divide(height);
    }
  }

  // Packed grades need no boxed keys or per-entry hash nodes.
  private static final class PackedMemo {
    private long[] mKeys = new long[0];
    private Z[] mValues = new Z[0];
    private int mSize;

    private int slot(long key) {
      final long original = key;
      key = (key ^ (key >>> 30)) * 0xBF58476D1CE4E5B9L;
      key = (key ^ (key >>> 27)) * 0x94D049BB133111EBL;
      final int mask = mKeys.length - 1;
      int i = (int) (key ^ (key >>> 31)) & mask;
      while (mValues[i] != null && mKeys[i] != original) {
        i = (i + 1) & mask;
      }
      return i;
    }

    private Z get(final long key) {
      return mSize == 0 ? null : mValues[slot(key)];
    }

    private void put(final long key, final Z value) {
      if (3L * (mSize + 1) > 2L * mKeys.length) {
        final long[] keys = mKeys;
        final Z[] values = mValues;
        final int length = Math.max(16, Math.multiplyExact(keys.length, 2));
        mKeys = new long[length];
        mValues = new Z[length];
        for (int j = 0; j < values.length; ++j) {
          if (values[j] != null) {
            final int i = slot(keys[j]);
            mKeys[i] = keys[j];
            mValues[i] = values[j];
          }
        }
      }
      final int i = slot(key);
      if (mValues[i] == null) {
        ++mSize;
        mKeys[i] = key;
      }
      mValues[i] = value;
    }
  }

  private static final class FixedMultisets {
    private final int[] mCycles;
    private final Z mClassSize;
    private final int mRowSum;
    private final boolean mBinary;
    private final boolean mBinaryIdentity;
    private final boolean mSplit;
    private final int[] mSuffix;
    private final int[] mEqualSuffix;
    private final List<Step> mSteps = new ArrayList<>();
    private final PackedMemo mMemo = new PackedMemo();
    private final Map<Vector, Z> mWideMemo = new HashMap<>();
    private final DynamicArray<Z> mRankMemo;
    private final int[][] mRanks;
    private final List<int[]> mScratch = new ArrayList<>();
    private final int mBits;

    private FixedMultisets(final int[] cycles, final int rowSum, final boolean binary) {
      mSplit = binary && cycles[cycles.length - 1] == 1;
      mCycles = mSplit ? Arrays.copyOf(cycles, cycles.length - 1) : cycles;
      mRowSum = mSplit ? rowSum - 1 : rowSum;
      mBinary = binary;
      mBits = 63 / mCycles.length;
      final int columns = Arrays.stream(cycles).sum();
      mClassSize = Functions.FACTORIAL.z(columns).divide(centralizer(cycles));
      final boolean identity = mCycles.length == columns - (mSplit ? 1 : 0);
      mBinaryIdentity = binary && identity;
      mRankMemo = identity ? new DynamicArray<>() : null;
      mRanks = mRankMemo == null ? null : new int[mCycles.length][0];
      mSuffix = new int[mCycles.length + 1];
      mEqualSuffix = new int[mCycles.length + 1];
      for (int j = mCycles.length - 1; j >= 0; --j) {
        mSuffix[j] = mSuffix[j + 1] + mCycles[j];
        mEqualSuffix[j] = j + 1 < mCycles.length && mCycles[j] == mCycles[j + 1] ? mEqualSuffix[j + 1] + 1 : 1;
      }
      if (!mBinaryIdentity) {
        for (final Map.Entry<Vector, Z> entry : weights(mCycles, mRowSum, binary).entrySet()) {
          final int[] weight = entry.getKey().mValues;
          long total = 0;
          for (int j = 0; j < weight.length; ++j) {
            total += (long) weight[j] * mCycles[j];
          }
          mSteps.add(new Step(weight, entry.getValue(), Math.toIntExact(total / mRowSum)));
        }
      }
    }

    private void canonicalize(final int[] sums, final int height) {
      for (int start = 0; start < mCycles.length;) {
        int end = start + 1;
        while (end < mCycles.length && mCycles[end] == mCycles[start]) {
          ++end;
        }
        Arrays.sort(sums, start, end);
        start = end;
      }
      if (mBinary && !mSplit) {
        // Prefer the smaller upper bounds when both residuals have the same count.
        for (int end = sums.length; end > 0;) {
          int start = end - 1;
          while (start > 0 && mCycles[start - 1] == mCycles[end - 1]) {
            --start;
          }
          for (int j = end - 1; j >= start; --j) {
            final int complement = height - sums[start + end - 1 - j];
            if (complement != sums[j]) {
              if (complement < sums[j]) {
                complement(sums, height);
              }
              return;
            }
          }
          end = start;
        }
      }
    }

    private void complement(final int[] sums, final int height) {
      for (int start = 0; start < mCycles.length;) {
        int end = start + 1;
        while (end < mCycles.length && mCycles[end] == mCycles[start]) {
          ++end;
        }
        for (int lo = start, hi = end - 1; lo <= hi; ++lo, --hi) {
          final int old = sums[lo];
          sums[lo] = height - sums[hi];
          sums[hi] = height - old;
        }
        start = end;
      }
    }

    private void choose(final int[] sums, final int[] reduced, final int first, final int last,
                        final int remaining, final int d, final Z multiplicity, final Sum total) {
      if (remaining == 0) {
        total.add(coefficient(reduced), multiplicity);
        return;
      }
      if (remaining > last - first) {
        return;
      }
      int end = first + 1;
      while (end < last && sums[end] == sums[first]) {
        ++end;
      }
      final int group = end - first;
      final int min = Math.max(0, remaining - (last - end));
      for (int j = 0; j < min; ++j) {
        reduced[first + j] -= d;
      }
      for (int k = min; k <= Math.min(remaining, group); ++k) {
        final Z weight = k == 0 || k == group ? multiplicity : multiplicity.multiply(Binomial.binomial(group, k));
        choose(sums, reduced, end, last, remaining - k, d, weight, total);
        if (k < group) {
          reduced[first + k] -= d;
        }
      }
      System.arraycopy(sums, first, reduced, first, group);
    }

    private void binarySteps(final int[] sums, final int height, final int pivot, final Sum total) {
      final int first = pivot + 1;
      final int[] reduced = new int[sums.length];
      for (int d = 1; d <= sums[pivot]; ++d) {
        int last = sums.length;
        while (last > first && sums[last - 1] > height - d) {
          --last;
        }
        final int optional = mRowSum - 1 - (sums.length - last);
        if (optional >= 0 && optional <= last - first) {
          System.arraycopy(sums, 0, reduced, 0, sums.length);
          reduced[pivot] -= d;
          for (int j = last; j < sums.length; ++j) {
            reduced[j] -= d;
          }
          choose(sums, reduced, first, last, optional, d, Z.ONE, total);
        }
      }
    }

    private void orbitSteps(final int[] sums, final int height, final int pivot, final Sum total) {
      final int[] reduced = new int[sums.length];
      for (final Step step : mSteps) {
        final int[] weight = step.mWeight;
        if (weight[pivot] == 0) {
          continue;
        }
        int max = Integer.MAX_VALUE;
        for (int j = 0; j < sums.length && max != 0; ++j) {
          if (weight[j] != 0) {
            max = Math.min(max, sums[j] / weight[j]);
          }
          if (mBinary && weight[j] < step.mHeight) {
            max = Math.min(max, (height - sums[j]) / (step.mHeight - weight[j]));
          }
        }
        if (max > 0) {
          final Z multiplicity = weight[pivot] == 1 ? step.mOrbits : step.mOrbits.multiply(weight[pivot]);
          for (int d = 1; d <= max; ++d) {
            for (int j = 0; j < sums.length; ++j) {
              reduced[j] = sums[j] - d * weight[j];
            }
            total.add(coefficient(reduced), multiplicity);
          }
        }
      }
    }

    private Z evaluate(final int[] sums, final int height) {
      // Take the logarithmic derivative in just one coordinate.
      // A factor of weight v contributes v[pivot] * sum_{d>=1} x^(d*v).
      // Choosing a smallest positive margin skips all factors not using it.
      int pivot = 0;
      while (sums[pivot] == 0) {
        ++pivot;
      }
      if (!mBinaryIdentity) {
        for (int j = pivot + 1; j < sums.length; ++j) {
          if (sums[j] > 0 && sums[j] < sums[pivot]) {
            pivot = j;
          }
        }
      }
      final Sum total = new Sum();
      if (mBinaryIdentity) {
        binarySteps(sums, height, pivot, total);
      } else {
        orbitSteps(sums, height, pivot, total);
      }
      return total.divide(sums[pivot]);
    }

    private int rank(final int[] sums) {
      final int max = sums[sums.length - 1];
      if (mRankMemo == null || max > 500) {
        return -1;
      }
      if (mRanks[0].length <= max) {
        final int old = mRanks[0].length;
        for (int j = 0; j < sums.length; ++j) {
          mRanks[j] = Arrays.copyOf(mRanks[j], max + 1);
          for (int s = old; s <= max; ++s) {
            final Z b = Binomial.binomial(s + j, j + 1);
            mRanks[j][s] = b.bitLength() > 31 ? Integer.MAX_VALUE : b.intValue();
          }
        }
      }
      long rank = 0;
      for (int j = 0; j < sums.length; ++j) {
        rank += mRanks[j][sums[j]];
      }
      // Avoid paying for a huge, sparsely occupied rank space.
      return rank < 8_000_000 ? (int) rank : -1;
    }

    private Z boundary(final int[] sums, final int height) {
      int columns = 0;
      int degree = mRowSum;
      for (int j = 0; j < sums.length; ++j) {
        if (sums[j] == height) {
          degree -= mCycles[j];
        } else if (sums[j] != 0) {
          columns += mCycles[j];
        }
      }
      if (degree <= 1 || degree >= columns - 1) {
        // After removing forced columns, each row chooses one position,
        // or omits one position. The column sums force its multiplicity.
        return Z.ONE;
      }
      if (mBinaryIdentity && columns == 4) {
        // The remaining rows are edges of K4. The three opposite-edge
        // differences are forced; the three free increments sum to left.
        long left = 0;
        int first = 0;
        for (final int value : sums) {
          if (value != 0 && value != height) {
            if (first == 0) {
              first = value;
              left = first;
            } else {
              left -= Math.max(0, (long) first + value - height);
            }
          }
        }
        return left < 0 ? Z.ZERO : Binomial.binomial(left + 2, 2);
      }
      return null;
    }

    private Z coefficient(final int[] sums) {
      long total = 0;
      int max = 0;
      for (int j = 0; j < sums.length; ++j) {
        total += (long) sums[j] * mCycles[j];
        max = Math.max(max, sums[j]);
      }
      final int height = Math.toIntExact(total / mRowSum);
      if (mBinary && max > height) {
        return Z.ZERO;
      }
      if (height <= 1) {
        return Z.ONE;
      }
      if (mBinary) {
        final Z boundary = boundary(sums, height);
        if (boundary != null) {
          return boundary;
        }
      }
      final int[] ordered;
      if (height <= 1024) {
        // Every recursive transition reduces the height. Its scratch
        // array can therefore never overwrite a live parent margin.
        while (mScratch.size() <= height) {
          mScratch.add(new int[sums.length]);
        }
        ordered = mScratch.get(height);
        System.arraycopy(sums, 0, ordered, 0, sums.length);
      } else {
        ordered = sums.clone();
      }
      canonicalize(ordered, height);
      final int rank = rank(ordered);
      if (rank >= 0) {
        final Z memo = mRankMemo.get(rank);
        if (memo != null) {
          return memo;
        }
        final Z result = evaluate(ordered, height);
        mRankMemo.set(rank, result);
        return result;
      }
      long packed = 0;
      for (final int sum : ordered) {
        if (mBits < 31 && sum >= 1L << mBits) {
          packed = -1;
          break;
        }
        packed = (packed << mBits) | sum;
      }
      final Vector key = packed < 0 ? new Vector(ordered.clone()) : null;
      final Z memo = key == null ? mMemo.get(packed) : mWideMemo.get(key);
      if (memo != null) {
        return memo;
      }
      final Z result = evaluate(ordered, height);
      if (key == null) {
        mMemo.put(packed, result);
      } else {
        mWideMemo.put(key, result);
      }
      return result;
    }

    private Z profileMultiplicity(final int[] sums) {
      Z result = Z.ONE;
      for (int start = 0; start < sums.length;) {
        int left = mEqualSuffix[start];
        final int limit = start + left;
        while (start < limit) {
          int end = start + 1;
          while (end < limit && sums[end] == sums[start]) {
            ++end;
          }
          result = result.multiply(Binomial.binomial(left, end - start));
          left -= end - start;
          start = end;
        }
      }
      return result;
    }

    private void squareProfiles(final int n, final int[] sums, final int at, final long left, final Sum result) {
      if (at == sums.length) {
        if (left == 0) {
          final Z count = coefficient(sums);
          result.add(count.square(), profileMultiplicity(sums));
        }
        return;
      }
      final int length = mCycles[at];
      final int previous = at > 0 && mCycles[at - 1] == length ? sums[at - 1] : 0;
      final long minimum = Math.max(previous, (left - (long) n * mSuffix[at + 1] + length - 1) / length);
      final int maximum = (int) Math.min(n, left / (length * mEqualSuffix[at]));
      if (minimum > maximum) {
        return;
      }
      for (int s = (int) minimum; s <= maximum; ++s) {
        sums[at] = s;
        squareProfiles(n, sums, at + 1, left - (long) s * length, result);
      }
    }

    private Z count(final int n) {
      final int[] sums = new int[mCycles.length];
      if (mSplit) {
        // Split the rows by the bit in one fixed column. Complement the
        // other parts of its zero rows, giving two fixed multisets with
        // row sum one less and the same remaining margin profile.
        final Sum result = new Sum();
        squareProfiles(n, sums, 0, (long) n * mRowSum, result);
        return result.divide(1);
      }
      Arrays.fill(sums, n);
      return coefficient(sums);
    }
  }

  private static final class Burnside {
    private final List<FixedMultisets> mClasses = new ArrayList<>();
    private final Z mOrder;

    private Burnside(final int columns, final boolean binary) {
      final int sum = binary ? columns / 2 : columns;
      final IntegerPartition p = new IntegerPartition(columns);
      int[] cycles;
      while ((cycles = p.next()) != null) {
        mClasses.add(new FixedMultisets(cycles, sum, binary));
      }
      mOrder = Functions.FACTORIAL.z(columns);
    }

    private Z count(final int n) {
      Z result = Z.ZERO;
      for (final FixedMultisets fixed : mClasses) {
        result = result.add(fixed.count(n).multiply(fixed.mClassSize));
      }
      return result.divide(mOrder);
    }
  }

  private static BiFunction<Integer, Integer, Z> table(final boolean binary) {
    final Map<Integer, Burnside> cache = new LinkedHashMap<>(4, 0.75f, true);
    final BinarySixColumnOrbits sixColumns = binary ? new BinarySixColumnOrbits() : null;
    return (n, k) -> {
      final int small = Math.min(n, k);
      if (small < 2) {
        return Z.ONE;
      }
      if (binary && small == 3 && Math.max(n, k) <= BinarySixColumnOrbits.LIMIT) {
        return sixColumns.count(Math.max(n, k));
      }
      final int columns = binary ? Math.multiplyExact(2, small) : small;
      final Burnside model = cache.computeIfAbsent(columns, c -> new Burnside(c, binary));
      if (cache.size() > 3) {
        cache.remove(cache.keySet().iterator().next());
      }
      return model.count(Math.max(n, k));
    };
  }

  /**
   * Return the array of binary 2n by 2k orbit counts, with margins k and n.
   * @return the indexed counting function
   */
  public static BiFunction<Integer, Integer, Z> binary() {
    return table(true);
  }

  /**
   * Return the array of nonnegative n by k orbit counts, with margins k and n.
   * @return the indexed counting function
   */
  public static BiFunction<Integer, Integer, Z> nonnegative() {
    return table(false);
  }

  /**
   * Return one column of the binary or nonnegative array.
   * @param k the column index
   * @param binary whether to use the binary array
   * @return the indexed counting function
   */
  public static Function<Long, Z> column(final int k, final boolean binary) {
    final BiFunction<Integer, Integer, Z> array = table(binary);
    return n -> array.apply(Math.toIntExact(n), k);
  }
}
