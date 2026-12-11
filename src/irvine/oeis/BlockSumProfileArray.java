package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts rectangles with specified 2 by 2 block sums by grouping the
 * sums of consecutive entries in each row.
 * @author Gregory Morse
 */
public class BlockSumProfileArray extends UpperLeftTriangle {

  private static final int CACHED_WORDS = 1 << 20;
  private final int mQ;
  private final int mKinds;
  private final int[][] mPair;
  private final int[][] mCompatible;
  private final boolean mUnrestrictedRows;
  private final boolean mTernary;
  private final boolean[] mDiagonal;
  private final Map<Integer, Strip> mStrips = new LinkedHashMap<>(16, 0.75f, true);
  private final Map<Integer, List<Z>> mCounts = new LinkedHashMap<>();
  private int mCached = 0;
  private Strip mLargeStrip;

  /**
   * Define the rectangle array.
   * @param alphabet number of nonnegative values
   * @param sums allowed sums of the four corners
   */
  public BlockSumProfileArray(final int alphabet, final int... sums) {
    super(1, 2, 2, -1);
    if (alphabet < 1 || alphabet > 31) {
      throw new IllegalArgumentException();
    }
    mQ = alphabet;
    final boolean[] allowed = new boolean[4 * (alphabet - 1) + 1];
    for (final int sum : sums) {
      allowed[sum] = true;
    }
    final int[] classes = new int[2 * mQ - 1];
    final Map<Long, Integer> index = new LinkedHashMap<>();
    final List<Integer> reps = new ArrayList<>();
    boolean unrestricted = true;
    for (int a = 0; a < classes.length; ++a) {
      long mask = 0;
      for (int b = 0; b < classes.length; ++b) {
        if (allowed[a + b]) {
          mask |= 1L << b;
        }
      }
      if (mask == 0) {
        // A pair with no compatible partner cannot occur in any strip
        // of height at least two. Do not allocate a profile axis for it.
        classes[a] = -1;
        unrestricted = false;
        continue;
      }
      final Integer prior = index.get(mask);
      if (prior == null) {
        classes[a] = reps.size();
        index.put(mask, reps.size());
        reps.add(a);
      } else {
        classes[a] = prior;
      }
    }
    mKinds = reps.size();
    mUnrestrictedRows = unrestricted;
    mCompatible = new int[mKinds][];
    for (int a = 0; a < mKinds; ++a) {
      final int u = reps.get(a);
      mCompatible[a] = IntStream.range(0, mKinds).filter(b -> allowed[u + reps.get(b)]).toArray();
    }
    boolean ternary = mKinds == 3;
    mDiagonal = new boolean[mKinds];
    for (int a = 0; a < mKinds; ++a) {
      for (int b = 0; b < mKinds; ++b) {
        final boolean accept = allowed[reps.get(a) + reps.get(b)];
        if (a == b) {
          mDiagonal[a] = accept;
        } else {
          ternary &= accept;
        }
      }
    }
    mTernary = ternary;
    mPair = new int[mQ][mQ];
    for (int a = 0; a < mQ; ++a) {
      for (int b = 0; b < mQ; ++b) {
        mPair[a][b] = classes[a + b];
      }
    }
    hasRAM(true);
  }

  private static int ceilLog2(final int n) {
    return Integer.SIZE - Integer.numberOfLeadingZeros(n - 1);
  }

  private final class Strip {
    private final int mWidth;
    private final int[] mMultiplicity;
    private final int mMaxMultiplicity;
    private final int mLimbBits;
    private final long mMask;
    private int mHeight = 1;
    private int mLimbs = 1;
    private int mBits;
    private long[] mWeights;

    private Strip(final int width) {
      mWidth = width;
      // Row multiplicities fit in an int whenever the full row alphabet does.
      Z.valueOf(mQ).pow(width).intValueExact();
      mMultiplicity = new int[Z.valueOf(mKinds).pow(width - 1).intValueExact()];
      final int[][] scratch = new int[width][mQ];
      Arrays.fill(scratch[0], 1);
      rows(scratch, 0, 0);
      int max = 1;
      mWeights = new long[mMultiplicity.length];
      for (int i = 0; i < mMultiplicity.length; ++i) {
        max = Math.max(max, mMultiplicity[i]);
        mWeights[i] = mMultiplicity[i];
      }
      mMaxMultiplicity = max;
      mBits = Integer.SIZE - Integer.numberOfLeadingZeros(max);
      mLimbBits = Math.min(60, 62 - ceilLog2(Math.max(mKinds, max)));
      mMask = (1L << mLimbBits) - 1;
    }

    private void rows(final int[][] scratch, final int depth, final int code) {
      final int[] weights = scratch[depth];
      if (depth + 1 == mWidth) {
        int total = 0;
        for (final int weight : weights) {
          total += weight;
        }
        mMultiplicity[code] = total;
        return;
      }
      final int[] next = scratch[depth + 1];
      for (int t = 0; t < mKinds; ++t) {
        int total = 0;
        for (int b = 0; b < mQ; ++b) {
          int weight = 0;
          for (int a = 0; a < mQ; ++a) {
            if (mPair[a][b] == t) {
              weight += weights[a];
            }
          }
          next[b] = weight;
          total += weight;
        }
        if (total != 0) {
          rows(scratch, depth + 1, code * mKinds + t);
        }
      }
    }

    private void distribute(final long[] weights, final int limbs) {
      if (mKinds == 2 && mCompatible[0].length == 2 && mCompatible[1].length == 1 && mCompatible[1][0] == 0) {
        distributeBinary(weights, limbs);
        return;
      }
      if (mTernary) {
        distributeTernary(weights, limbs);
        return;
      }
      final long[] tile = new long[mKinds * limbs];
      int step = limbs;
      // Compatibility is independent at each position of the profile.
      // Apply one copy of its small transfer matrix along each tensor axis.
      for (int k = 1; k < mWidth; ++k) {
        for (int outer = 0; outer < weights.length; outer += mKinds * step) {
          for (int offset = 0; offset < step; offset += limbs) {
            final int base = outer + offset;
            for (int a = 0; a < mKinds; ++a) {
              System.arraycopy(weights, base + a * step, tile, a * limbs, limbs);
            }
            for (int b = 0; b < mKinds; ++b) {
              long sum = 0;
              for (int j = 0; j < limbs; ++j) {
                for (final int a : mCompatible[b]) {
                  sum += tile[a * limbs + j];
                }
                weights[base + b * step + j] = sum & mMask;
                sum >>>= mLimbBits;
              }
            }
          }
        }
        step *= mKinds;
      }
    }

    private void distributeBinary(final long[] weights, final int limbs) {
      int step = limbs;
      for (int k = 1; k < mWidth; ++k) {
        for (int outer = 0; outer < weights.length; outer += 2 * step) {
          for (int p = outer; p < outer + step; p += limbs) {
            long carry = 0;
            for (int j = p; j < p + limbs; ++j) {
              final long low = weights[j];
              carry += low + weights[j + step];
              weights[j] = carry & mMask;
              weights[j + step] = low;
              carry >>>= mLimbBits;
            }
          }
        }
        step *= 2;
      }
    }

    private void distributeTernary(final long[] weights, final int limbs) {
      int step = limbs;
      for (int k = 1; k < mWidth; ++k) {
        for (int outer = 0; outer < weights.length; outer += 3 * step) {
          for (int p = outer; p < outer + step; p += limbs) {
            long a = 0;
            long b = 0;
            long c = 0;
            for (int j = p; j < p + limbs; ++j) {
              final long x = weights[j];
              final long y = weights[j + step];
              final long z = weights[j + 2 * step];
              final long sum = x + y + z;
              a += sum - (mDiagonal[0] ? 0 : x);
              b += sum - (mDiagonal[1] ? 0 : y);
              c += sum - (mDiagonal[2] ? 0 : z);
              weights[j] = a & mMask;
              weights[j + step] = b & mMask;
              weights[j + 2 * step] = c & mMask;
              a >>>= mLimbBits;
              b >>>= mLimbBits;
              c >>>= mLimbBits;
            }
          }
        }
        step *= 3;
      }
    }

    private Z extendRow() {
      final int bits = mBits + ceilLog2(mMultiplicity.length) + ceilLog2(mMaxMultiplicity);
      final int limbs = (bits + mLimbBits - 1) / mLimbBits;
      if (mLimbs != limbs) {
        final long[] next = new long[Math.multiplyExact(mMultiplicity.length, limbs)];
        final int copy = Math.min(mLimbs, limbs);
        for (int k = 0; k < mMultiplicity.length; ++k) {
          System.arraycopy(mWeights, k * mLimbs, next, k * limbs, copy);
        }
        mWeights = next;
        mLimbs = limbs;
      }
      distribute(mWeights, limbs);
      final long[] total = new long[limbs + 1];
      mBits = 1;
      for (int k = 0; k < mMultiplicity.length; ++k) {
        long carry = 0;
        long sum = 0;
        final int base = k * limbs;
        for (int j = 0; j < limbs; ++j) {
          carry += mWeights[base + j] * mMultiplicity[k];
          final long value = carry & mMask;
          mWeights[base + j] = value;
          carry >>>= mLimbBits;
          if (value != 0) {
            mBits = Math.max(mBits, j * mLimbBits + Long.SIZE - Long.numberOfLeadingZeros(value));
          }
          sum += total[j] + value;
          total[j] = sum & mMask;
          sum >>>= mLimbBits;
        }
        total[limbs] += sum;
      }
      Z out = Z.valueOf(total[limbs]);
      for (int j = limbs - 1; j >= 0; --j) {
        out = out.shiftLeft(mLimbBits).add(total[j]);
      }
      return out;
    }

    private void extend(final int height, final List<Z> counts) {
      while (mHeight < height) {
        final Z next = extendRow();
        if (++mHeight - 2 == counts.size()) {
          counts.add(next);
        }
      }
    }
  }

  private void retain(final int width, final Strip strip) {
    final int words = strip.mWeights.length;
    if (words > CACHED_WORDS) {
      mLargeStrip = strip;
    } else {
      while (words + mCached > CACHED_WORDS || mStrips.size() >= 24) {
        final int oldest = mStrips.keySet().iterator().next();
        mCached -= mStrips.remove(oldest).mWeights.length;
      }
      mStrips.put(width, strip);
      mCached += words;
    }
  }

  @Override
  public Z matrixElement(final int rows, final int cols) {
    final int width = Math.min(rows, cols);
    final int height = Math.max(rows, cols);
    if (width < 2) {
      return Z.valueOf(mQ).pow((long) rows * cols);
    }
    if (mKinds == 0) {
      return Z.ZERO;
    }
    if (mKinds == 1 && mUnrestrictedRows) {
      return Z.valueOf(mQ).pow((long) rows * cols);
    }
    final List<Z> counts = mCounts.computeIfAbsent(width, k -> new ArrayList<>());
    if (counts.size() <= height - 2) {
      Strip strip = mStrips.remove(width);
      final Strip large = mLargeStrip;
      mLargeStrip = null;
      if (strip == null) {
        strip = large != null && large.mWidth == width ? large : new Strip(width);
      } else {
        mCached -= strip.mWeights.length;
      }
      strip.extend(height, counts);
      retain(width, strip);
    }
    return counts.get(height - 2);
  }
}
