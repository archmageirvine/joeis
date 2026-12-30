package irvine.math.graph;

import java.util.Arrays;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

/**
 * Count extensions of an unlabeled poset by a specified set of maximal points.
 * @author Gregory Morse
 */
public final class MaximalExtensions {

  private final int[] mDown;
  private final int[] mRank;
  private final int[] mIdeals;
  private final int[] mMap;
  private final int[] mImage;
  private final int mMaxima;
  private final int mK;
  private Z mSum = Z.ZERO;
  private Z mAut = Z.ZERO;

  /**
   * Construct a counter.
   * @param poset strict order with edges directed upwards
   * @param k number of new maximal points
   */
  public MaximalExtensions(final Graph poset, final int k) {
    final int n = poset.order();
    if (n >= Integer.SIZE - 1) {
      throw new UnsupportedOperationException();
    }
    mK = k;
    mDown = new int[n];
    mRank = new int[n];
    int maxima = (1 << n) - 1;
    for (int i = 0; i < n; ++i) {
      for (int j = 0; j < n; ++j) {
        if (poset.isAdjacent(i, j)) {
          mDown[j] |= 1 << i;
          mRank[i] += n;
          ++mRank[j];
          maxima &= ~(1 << i);
        }
      }
    }
    mMaxima = maxima;
    mMap = new int[n];
    mImage = new int[1 << n];
    final int[] ideals = new int[1 << n];
    int size = 0;
    for (int mask = 0; mask < ideals.length; ++mask) {
      if (ideal(mask)) {
        ideals[size++] = mask;
      }
    }
    mIdeals = Arrays.copyOf(ideals, size);
  }

  private boolean ideal(final int mask) {
    for (int t = mask; t != 0; t &= t - 1) {
      if ((mDown[Integer.numberOfTrailingZeros(t)] & ~mask) != 0) {
        return false;
      }
    }
    return true;
  }

  private int image(final int mask) {
    int res = 0;
    for (int t = mask; t != 0; t &= t - 1) {
      res |= 1 << mMap[Integer.numberOfTrailingZeros(t)];
    }
    return res;
  }

  // A fixed multiset of ideals has constant multiplicity on each orbit.
  // Inclusion-exclusion ensures that every old maximum lies below a new one.
  private Z fixed() {
    for (final int ideal : mIdeals) {
      mImage[ideal] = image(ideal);
    }
    int reps = 0;
    for (int t = mMaxima; t != 0; t &= t - 1) {
      final int bit = Integer.lowestOneBit(t);
      int x = image(bit);
      while (x > bit) {
        x = image(x);
      }
      if (x == bit) {
        reps |= bit;
      }
    }
    final Z[] counts = new Z[mK + 1];
    Z sum = Z.ZERO;
    for (int mask = reps; ; mask = (mask - 1) & reps) {
      Arrays.fill(counts, Z.ZERO);
      counts[0] = Z.ONE;
      int singles = 0;
      int pairs = 0;
      for (final int ideal : mIdeals) {
        if ((mask & ideal) != 0) {
          continue;
        }
        int len = 1;
        int x = mImage[ideal];
        while (x > ideal && (x & mask) == 0 && len <= mK) {
          x = mImage[x];
          ++len;
        }
        if (x == ideal && len <= mK) {
          if (mK == 2) {
            if (len == 1) {
              ++singles;
            } else {
              ++pairs;
            }
          } else {
            for (int i = len; i <= mK; ++i) {
              counts[i] = counts[i].add(counts[i - len]);
            }
          }
        }
      }
      final Z value = mK == 2 ? Z.valueOf((long) singles * (singles + 1) / 2 + pairs) : counts[mK];
      sum = (Integer.bitCount(mask) & 1) == 0 ? sum.add(value) : sum.subtract(value);
      if (mask == 0) {
        return sum;
      }
    }
  }

  private void permute(final int pos, final int used) {
    if (pos == mMap.length) {
      mAut = mAut.add(1);
      mSum = mSum.add(fixed());
      return;
    }
    final int lower = image(mDown[pos] & ((1 << pos) - 1));
    for (int i = 0; i < mMap.length; ++i) {
      if ((used & (1 << i)) == 0 && mRank[pos] == mRank[i] && (mDown[i] & used) == lower) {
        mMap[pos] = i;
        if (compatible(pos, i)) {
          permute(pos + 1, used | (1 << i));
        }
      }
    }
  }

  private boolean compatible(final int pos, final int i) {
    for (int j = 0; j < pos; ++j) {
      if (((mDown[j] >>> pos) & 1) != ((mDown[mMap[j]] >>> i) & 1)) {
        return false;
      }
    }
    return true;
  }

  /**
   * Count extensions up to isomorphism by averaging over automorphisms.
   * @return number of extensions
   */
  public Z count() {
    if (mAut.isZero()) {
      if (mMaxima == (1 << mMap.length) - 1 && mMap.length > 0) {
        // For an antichain it suffices to visit the cycle types.
        final IntegerPartition part = new IntegerPartition(mMap.length);
        int[] p;
        while ((p = part.next()) != null) {
          int start = 0;
          for (final int len : p) {
            for (int j = 0; j < len; ++j) {
              mMap[start + j] = start + (j + 1) % len;
            }
            start += len;
          }
          final Z weight = IntegerPartition.permCount(p);
          mAut = mAut.add(weight);
          mSum = mSum.add(weight.multiply(fixed()));
        }
      } else {
        permute(0, 0);
      }
    }
    return mSum.divide(mAut);
  }
}
