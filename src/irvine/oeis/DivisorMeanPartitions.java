package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;

/**
 * Counts partitions of the divisors of an integer subject to mean constraints.
 * @author Gregory Morse
 */
public final class DivisorMeanPartitions {

  /** Condition on the means of two blocks. */
  public enum Mean {
    /** Equal arithmetic means. */
    EQUAL,
    /** Integer arithmetic means, no singleton blocks. */
    ARITHMETIC,
    /** Integer harmonic means, no singleton blocks. */
    HARMONIC
  }

  private DivisorMeanPartitions() {
  }

  private static final class Weights {
    private final long[] mParts;
    private final long[] mPrefix;
    private final Map<Long, Z> mMemo = new HashMap<>();
    private final long mStride;
    private final boolean mExists;

    private Weights(final long n, final boolean exists) {
      mParts = ZUtils.toLong(Jaguar.factor(n).divisorsSorted());
      mPrefix = new long[mParts.length + 1];
      for (int j = 0; j < mParts.length; ++j) {
        mPrefix[j + 1] = Math.addExact(mPrefix[j], mParts[j]);
      }
      mStride = (mParts.length + 1L) * (mParts.length + 1L);
      mExists = exists;
    }

    private boolean feasible(final int length, final int size, final long target) {
      return size <= length && mPrefix[size] <= target && target <= mPrefix[length] - mPrefix[length - size];
    }

    private Z subsets(final int length, final int size, final long target) {
      if (!feasible(length, size, target)) {
        return Z.ZERO;
      }
      if (target == mPrefix[size] || target == mPrefix[length] - mPrefix[length - size]) {
        return Z.ONE;
      }
      if (size == 1) {
        return Arrays.binarySearch(mParts, 0, length, target) < 0 ? Z.ZERO : Z.ONE;
      }
      if (size > length / 2) {
        return subsets(length, length - size, mPrefix[length] - target);
      }
      if (target < mParts[length - 1]) {
        return subsets(length - 1, size, target);
      }
      final long key = target < Long.MAX_VALUE / mStride
        ? target * mStride + (long) length * (mParts.length + 1) + size : -1;
      final Z old = length >= 12 ? mMemo.get(key) : null;
      if (old != null) {
        return old;
      }
      final Z take = subsets(length - 1, size - 1, target - mParts[length - 1]);
      final Z result = mExists && !take.isZero() ? take : take.add(subsets(length - 1, size, target));
      if (length >= 12 && key >= 0 && mMemo.size() < 160000) {
        mMemo.put(key, result);
      }
      return result;
    }

    private Z modular(final int size, final int modulus, final int target) {
      final int length = mParts.length - 1;
      final int width = mExists ? 1 : mParts.length;
      final long bits = (long) modulus * width;
      final Z mask = Z.ONE.shiftLeft(bits).subtract(1);
      final Z[] counts = new Z[size + 1];
      Arrays.fill(counts, Z.ZERO);
      counts[0] = Z.ONE;
      for (int j = 0; j < length; ++j) {
        final long shift = (mParts[j] % modulus) * width;
        for (int k = Math.min(size, j + 1); k > 0; --k) {
          final Z source = counts[k - 1];
          if (!source.isZero()) {
            // A left shift with wraparound adds the part modulo modulus.
            // Digits cannot carry: there are fewer than 2^width subsets.
            final Z term = shift == 0 ? source : source.shiftLeft(shift).and(mask).or(source.shiftRight(bits - shift));
            counts[k] = mExists ? counts[k].or(term) : counts[k].add(term);
          }
        }
      }
      return counts[size].shiftRight((long) target * width).and(Z.ONE.shiftLeft(width).subtract(1));
    }

    private Z arith(final int size, final long total) {
      final int length = mParts.length;
      final int other = length - size;
      final int gcd = Functions.GCD.i(size, other);
      if (total % gcd != 0) {
        return Z.ZERO;
      }
      final int modulus = size / gcd * other;
      for (int k = 0; k < modulus; k += size) {
        if ((total - k) % other == 0) {
          final int target = (int) Math.floorMod(k - mParts[length - 1], (long) modulus);
          return modular(size - 1, modulus, target);
        }
      }
      throw new IllegalStateException();
    }

    private Z harmonic(final long n, final int size, final long total) {
      final int length = mParts.length;
      final Z left = Z.valueOf(n).multiply(size);
      final Z right = Z.valueOf(n).multiply(length - size);
      final long low = mParts[length - 1] + mPrefix[size - 1];
      final long high = total - mPrefix[length - size];
      Z result = Z.ZERO;
      for (final Z d : Jaguar.factor(left).divisorsSorted()) {
        if (d.compareTo(Z.valueOf(high)) > 0) {
          break;
        }
        final long s = d.longValueExact();
        if (s >= low && right.mod(Z.valueOf(total - s)).isZero()) {
          final Z count = subsets(length - 1, size - 1, s - mParts[length - 1]);
          if (mExists && !count.isZero()) {
            return count;
          }
          result = result.add(count);
        }
      }
      return result;
    }

    private Z count(final long n, final Mean rule) {
      final int length = mParts.length;
      final long total = mPrefix[length];
      final int margin = rule == Mean.EQUAL ? 1 : 2;
      Z result = Z.ZERO;
      for (int k = margin; k <= length - margin; ++k) {
        final Z count;
        // Anchor the largest divisor, so each unordered split is counted once.
        switch (rule) {
          case EQUAL:
            final int gcd = (int) Functions.GCD.l(total, length);
            final int step = length / gcd;
            count = k % step == 0 ? subsets(length - 1, k - 1, total / gcd * (k / step) - mParts[length - 1]) : Z.ZERO;
            break;
          case ARITHMETIC:
            count = arith(k, total);
            break;
          default:
            // Taking reciprocals amounts to replacing each divisor d
            // by n/d, a permutation of the divisor set.
            count = harmonic(n, k, total);
            break;
        }
        if (mExists && !count.isZero()) {
          return count;
        }
        result = result.add(count);
      }
      return result;
    }
  }

  private static final class Blocks {
    private final Weights mWeights;
    private final List<List<Z>> mBlocks = new ArrayList<>();
    private final Map<Z, Z> mMemo = new HashMap<>();
    private final boolean mExists;

    private Blocks(final Weights weights, final boolean exists) {
      mWeights = weights;
      mExists = exists;
      for (int k = 0; k < mWeights.mParts.length; ++k) {
        mBlocks.add(new ArrayList<>());
      }
    }

    private void collect(final int length, final int size, final long target, final Z mask) {
      if (mWeights.feasible(length, size, target)) {
        if (size == 0) {
          mBlocks.get(mask.getLowestSetBit()).add(mask);
        } else {
          if (mWeights.mParts[length - 1] <= target) {
            collect(length - 1, size - 1, target - mWeights.mParts[length - 1], mask.setBit(length - 1));
          }
          collect(length - 1, size, target, mask);
        }
      }
    }

    private Z cover(final Z left) {
      if (left.isZero()) {
        return Z.ONE;
      }
      final Z old = mMemo.get(left);
      if (old != null) {
        return old;
      }
      Z count = Z.ZERO;
      // Only the block containing the least unused divisor may be chosen
      // next. This removes the order of the blocks without division.
      for (final Z block : mBlocks.get(left.getLowestSetBit())) {
        if (block.andNot(left).isZero()) {
          final Z ways = cover(left.xor(block));
          if (mExists && !ways.isZero()) {
            return ways;
          }
          count = count.add(ways);
        }
      }
      mMemo.put(left, count);
      return count;
    }

    private Z count(final long n) {
      final int length = mWeights.mParts.length;
      final long total = mWeights.mPrefix[length];
      if (mExists && length >= 2 && Z.valueOf(n).multiply(length).mod(Z.valueOf(total)).isZero()) {
        return Z.ONE;
      }
      for (int k = 2; k <= length; ++k) {
        final long low = mWeights.mPrefix[k];
        final long high = total - mWeights.mPrefix[length - k];
        for (final Z d : Jaguar.factor(Z.valueOf(n).multiply(k)).divisorsSorted()) {
          if (d.compareTo(Z.valueOf(high)) > 0) {
            break;
          }
          final long target = d.longValueExact();
          if (target >= low) {
            collect(length, k, target, Z.ZERO);
          }
        }
      }
      return cover(Z.ONE.shiftLeft(length).subtract(1));
    }
  }

  /**
   * Count bisections satisfying the specified rule.
   * @param n number to obtain divisors from
   * @param rule condition on the means
   * @return the number of unordered bisections
   */
  public static Z bisections(final long n, final Mean rule) {
    return new Weights(n, false).count(n, rule);
  }

  /**
   * Test whether a qualifying bisection exists.
   * @param n number to obtain divisors from
   * @param rule condition on the means
   * @return whether the partition exists
   */
  public static boolean hasBisection(final long n, final Mean rule) {
    return !new Weights(n, true).count(n, rule).isZero();
  }

  /**
   * Count divisor partitions with integral harmonic means and no singletons.
   * @param n number to obtain divisors from
   * @return the number of partitions
   */
  public static Z harmonicPartitions(final long n) {
    return new Blocks(new Weights(n, false), false).count(n);
  }

  /**
   * Test whether such a harmonic partition exists.
   * @param n number to obtain divisors from
   * @return whether the partition exists
   */
  public static boolean hasHarmonicPartition(final long n) {
    return !new Blocks(new Weights(n, true), true).count(n).isZero();
  }

  /** Positions of strict records in the number of divisor bisections. */
  public static class Records extends Sequence1 {
    private final Mean mRule;
    private long mN = 0;
    private Z mBest = Z.NEG_ONE;

    /**
     * Construct the record sequence.
     * @param rule condition on the means
     */
    protected Records(final Mean rule) {
      mRule = rule;
    }

    @Override
    public Z next() {
      while (true) {
        final Weights weights = new Weights(++mN, false);
        if (weights.mParts.length < mBest.bitLength()) {
          continue;
        }
        final Z count = weights.count(mN, mRule);
        if (count.compareTo(mBest) > 0) {
          mBest = count;
          return Z.valueOf(mN);
        }
      }
    }
  }
}
