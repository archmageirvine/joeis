package irvine.oeis.recur;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicIntArray;

/**
 * Greedy permutation in which the index of the selected prime factor
 * can increase by at most one at each step.
 * @author Gregory Morse
 */
public class PrimeFactorPermutation extends Sequence1 {

  private static final int BLOCK = 16;
  private final boolean mGreatest;
  private final DynamicIntArray mInverse;
  private int[] mRank = new int[0];
  private int[] mMin;
  private int mLimit = 1;
  private int mPosition = 0;
  private int mN = 0;

  /**
   * Construct the permutation or its inverse.
   * @param greatest use the greatest rather than the least prime factor
   * @param inverse return positions rather than values
   */
  protected PrimeFactorPermutation(final boolean greatest, final boolean inverse) {
    mGreatest = greatest;
    mInverse = inverse ? new DynamicIntArray() : null;
  }

  private void grow() {
    final int size = mRank.length == 0 ? BLOCK : Math.multiplyExact(mRank.length, 2);
    final int[] rank = new int[size];
    int index = 0;
    for (int p = 2; p < size; ++p) {
      if (rank[p] == 0) {
        ++index;
        if (mGreatest || p == 2) {
          for (int k = p; k < size; k += p) {
            rank[k] = index;
          }
        } else {
          rank[p] = index;
          // Smaller multiples and even multiples already have a smaller factor.
          if ((long) p * p < size) {
            for (int k = p * p; k < size; k += 2 * p) {
              if (rank[k] == 0) {
                rank[k] = index;
              }
            }
          }
        }
      }
    }
    rank[0] = rank[1] = Integer.MAX_VALUE;
    for (int k = 2; k < mRank.length; ++k) {
      if (mRank[k] == Integer.MAX_VALUE) {
        rank[k] = Integer.MAX_VALUE;
      }
    }
    mRank = rank;
    // Each leaf gives the least rank still available in a block.
    final int base = size / BLOCK;
    mMin = new int[2 * base];
    for (int k = 0; k < base; ++k) {
      mMin[base + k] = minimum(k * BLOCK);
    }
    for (int k = base - 1; k > 0; --k) {
      mMin[k] = Math.min(mMin[2 * k], mMin[2 * k + 1]);
    }
  }

  private int minimum(final int start) {
    int min = Integer.MAX_VALUE;
    for (int k = start; k < start + BLOCK; ++k) {
      min = Math.min(min, mRank[k]);
    }
    return min;
  }

  private int advance() {
    if (++mPosition == 1) {
      return 1;
    }
    while (mMin == null || mMin[1] > mLimit) {
      grow();
    }
    final int base = mRank.length / BLOCK;
    int node = 1;
    while (node < base) {
      node *= 2;
      if (mMin[node] > mLimit) {
        ++node;
      }
    }
    final int start = (node - base) * BLOCK;
    int k = start;
    while (mRank[k] > mLimit) {
      ++k;
    }
    mLimit = mRank[k] + 1;
    mRank[k] = Integer.MAX_VALUE;
    int min = minimum(start);
    while (min != mMin[node]) {
      mMin[node] = min;
      node /= 2;
      if (node == 0) {
        break;
      }
      min = Math.min(mMin[2 * node], mMin[2 * node + 1]);
    }
    return k;
  }

  @Override
  public Z next() {
    if (mInverse == null) {
      return Z.valueOf(advance());
    }
    ++mN;
    while (mInverse.get(mN) == 0) {
      final int k = advance();
      mInverse.set(k, mPosition);
    }
    return Z.valueOf(mInverse.get(mN));
  }
}
