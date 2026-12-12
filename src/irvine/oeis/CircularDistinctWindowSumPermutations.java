package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.util.Permutation;

/**
 * Unoriented cyclic permutations with distinct fixed-width window sums.
 * @author Gregory Morse
 */
public class CircularDistinctWindowSumPermutations extends AbstractSequence {

  private final int mWidth;
  private int mN;
  private int mMinimum;
  private int[] mPermutation;
  private long[] mLastMasks;

  /**
   * Construct the cyclic permutation counter.
   * @param width number of consecutive entries in each window
   */
  protected CircularDistinctWindowSumPermutations(final int width) {
    super(width + 1);
    mWidth = width;
    mN = width;
  }

  private long finish(final int previous, final long seen) {
    int sum = previous;
    long mask = seen;
    for (int k = 0; k < mWidth - 1; ++k) {
      sum += mPermutation[k] - mPermutation[mN - mWidth + k];
      final long bit = 1L << (sum - mMinimum);
      if ((mask & bit) != 0) {
        return 0;
      }
      mask |= bit;
    }
    return 1;
  }

  private long search(final int depth, final int free, final int previous, final long seen) {
    if (free == 0) {
      return finish(previous, seen);
    }
    long count = 0;
    final int old = depth < mWidth ? 0 : mPermutation[depth - mWidth];
    final int allowed = depth == mN - 1 ? free & (-1 << (mPermutation[1] + 1)) : free;
    for (int remaining = allowed; remaining != 0; remaining &= remaining - 1) {
      final int i = Integer.numberOfTrailingZeros(remaining);
      final int sum = previous + i - old;
      if (depth < mWidth - 1) {
        mPermutation[depth] = i;
        count += search(depth + 1, free ^ (1 << i), sum, seen);
      } else {
        final long bit = 1L << (sum - mMinimum);
        if ((seen & bit) == 0) {
          mPermutation[depth] = i;
          count += search(depth + 1, free ^ (1 << i), sum, seen | bit);
        }
      }
    }
    return count;
  }

  private int complementWeight(final int left, final int right) {
    final int difference = (mN - 1 - Math.max(left, right)) - mPermutation[1];
    return difference > 0 ? 2 : difference == 0 ? 1 : 0;
  }

  private long sumBit(final int sum) {
    return 1L << (sum - mMinimum);
  }

  private long finishFour(final int free, final int leftSum, final long seen, final int weight) {
    final int u = mPermutation[1];
    final int uv = u + mPermutation[2];
    final int z = mPermutation[mN - 5];
    final int yz = z + mPermutation[mN - 6];
    final int xyz = yz + mPermutation[mN - 7];
    // The four remaining entries form one window in every order.
    final long fixed = sumBit(leftSum);
    if ((fixed & seen) != 0) {
      return 0;
    }
    final long blocked = fixed | seen;
    int ends = 0;
    for (int mask = free & (-1 << (u + 1)); mask != 0; mask &= mask - 1) {
      final int d = Integer.numberOfTrailingZeros(mask);
      final long b1 = sumBit(z + leftSum - d);
      final long b2 = sumBit(uv + d);
      if (b1 != b2 && ((b1 | b2) & blocked) == 0) {
        ends |= 1 << d;
        mLastMasks[d] = b1 | b2;
      }
    }
    long count = 0;
    if (ends != 0) {
      for (int mask = free; mask != 0; mask &= mask - 1) {
        final int a = Integer.numberOfTrailingZeros(mask);
        final long b1 = sumBit(xyz + a);
        final long b2 = sumBit(leftSum - a);
        final long fa = b1 | b2;
        if (b1 != b2 && (fa & blocked) == 0) {
          final int unused = free ^ (1 << a);
          final int last = ends & unused;
          if (last == 0) {
            continue;
          }
          final long unavailable = blocked | fa;
          for (int rest = unused; rest != 0; rest &= rest - 1) {
            final int b = Integer.numberOfTrailingZeros(rest);
            final int ab = a + b;
            final long b3 = sumBit(yz + ab);
            final long b4 = sumBit(leftSum - ab + u);
            final long both = b3 | b4;
            if (b3 != b4 && (both & unavailable) == 0) {
              final long newSums = fa | both;
              for (int ds = last & ~(1 << b); ds != 0; ds &= ds - 1) {
                final int d = Integer.numberOfTrailingZeros(ds);
                if ((newSums & mLastMasks[d]) == 0) {
                  if (weight >= 0) {
                    count += weight;
                  } else {
                    final int c = Integer.numberOfTrailingZeros(unused ^ (1 << b) ^ (1 << d));
                    final int biggest = mN - 1;
                    if (z == biggest) {
                      count += complementWeight(mPermutation[mN - 6], a);
                    } else if (a == biggest) {
                      count += complementWeight(z, b);
                    } else if (b == biggest) {
                      count += complementWeight(a, c);
                    } else if (c == biggest) {
                      count += complementWeight(b, d);
                    } else {
                      count += complementWeight(c, 0);
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
    return count;
  }

  private long searchFour(final int depth, final int free, final int leftSum, final long seen, final int weight) {
    if (depth == mN - 4) {
      return finishFour(free, leftSum, seen, weight);
    }
    final int last = mPermutation[depth - 1];
    final int prefix = depth >= 3 ? last + mPermutation[depth - 2] + mPermutation[depth - 3] : 0;
    long count = 0;
    for (int rest = free; rest != 0; rest &= rest - 1) {
      final int i = Integer.numberOfTrailingZeros(rest);
      final long bit = depth >= 3 ? sumBit(prefix + i) : 0;
      if ((bit & seen) == 0) {
        mPermutation[depth] = i;
        final int nextWeight = weight < 0 && last == mN - 1 ? complementWeight(mPermutation[depth - 2], i) : weight;
        if (nextWeight != 0) {
          count += searchFour(depth + 1, free ^ (1 << i), leftSum - i, seen | bit, nextWeight);
        }
      }
    }
    return count;
  }

  private boolean distinct() {
    final Set<Long> sums = new HashSet<>();
    long sum = 0;
    for (int k = 0; k < mWidth; ++k) {
      sum += mPermutation[k];
    }
    for (int start = 0; start < mN; ++start) {
      if (!sums.add(sum)) {
        return false;
      }
      sum += mPermutation[(start + mWidth) % mN] - mPermutation[start];
    }
    return true;
  }

  private Z generalCount() {
    Z count = Z.ZERO;
    final Permutation perm = new Permutation(mN - 1);
    int[] p;
    while ((p = perm.next()) != null) {
      if (p[0] < p[p.length - 1]) {
        for (int k = 0; k < p.length; ++k) {
          mPermutation[k + 1] = p[k] + 1;
        }
        if (distinct()) {
          count = count.add(1);
        }
      }
    }
    return count;
  }

  @Override
  public Z next() {
    mPermutation = new int[++mN];
    // Fix 0 to remove rotation, and order its neighbors to remove reversal.
    if (mN <= 20 && (long) mWidth * (mN - mWidth) < Long.SIZE) {
      mMinimum = mWidth * (mWidth - 1) / 2;
      if (mWidth == 4 && mN >= 8) {
        // Complementing the labels is an involution on unoriented cycles.
        // Compare the second label after re-anchoring at 0. Ties are left alone.
        mLastMasks = new long[mN];
        return Z.valueOf(searchFour(1, (1 << mN) - 2, mN * (mN - 1) / 2, 0, -1));
      }
      return Z.valueOf(search(1, (1 << mN) - 2, 0, 0));
    }
    return generalCount();
  }
}
