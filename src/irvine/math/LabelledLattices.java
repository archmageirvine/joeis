package irvine.math;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Count labelled finite lattices by adding all the atoms at each step.
 * @author Gregory Morse
 */
public final class LabelledLattices {

  // Omit the bottom; number the top 0, and larger elements before smaller ones.
  // A new atom is specified by its strict upper set S. For every two members
  // with nonzero meet, S must contain that meet. Two new atoms can coexist iff
  // their upper sets intersect in a principal filter (at their join).
  private static final int SPLIT = 7;
  private final int mIndex;
  private final int mStride;
  private int mOrdinal = 0;
  private final int mSize;
  private final int[] mUp;
  private final int[] mDown;
  private final int[] mComponent;
  private final int[][] mFilters;
  private final int[][] mCompatible;
  private final long[][][] mFactor;
  private final long[] mPartial;
  private final Z[] mTotal;
  private long mShort;
  private long mFull;

  private LabelledLattices(final int n, final int index, final int stride) {
    mIndex = index;
    mStride = stride;
    mSize = n - 1;
    mUp = new int[n];
    mDown = new int[n];
    mComponent = new int[n];
    mFilters = new int[n][];
    mCompatible = new int[n][];
    mPartial = new long[n];
    mTotal = new Z[n];
    Arrays.fill(mTotal, Z.ZERO);
    mFactor = new long[2 * n][n][n];
    for (int p = 1; p < mSize; ++p) {
      mFilters[p] = new int[1 << p];
      mCompatible[p] = new int[1 << p];
      factors(p);
    }
    mFilters[1][0] = 1;
    mUp[0] = 1;
    mDown[0] = 1;
    mPartial[1] = index == 0 ? 1 : 0;
  }

  private static int last(final int mask) {
    return Integer.SIZE - 1 - Integer.numberOfLeadingZeros(mask);
  }

  private boolean principal(final int s) {
    return mUp[last(s)] == s;
  }

  private void add(final int p, final long weight) {
    if (mPartial[p] > Long.MAX_VALUE - weight) {
      mTotal[p] = mTotal[p].add(mPartial[p]);
      mPartial[p] = 0;
    }
    mPartial[p] += weight;
  }

  // At the last extension, principal filters can be used freely. Count words
  // of length k on p such filters hitting h specified letters (uncovered atoms).
  private void factors(final int p) {
    final long[][] hit = new long[mSize - p + 1][p + 1];
    hit[0][0] = 1;
    for (int k = 1; k < hit.length; ++k) {
      for (int h = 0; h <= p; ++h) {
        hit[k][h] = (p - h) * hit[k - 1][h] + (h == 0 ? 0 : h * hit[k - 1][h - 1]);
      }
    }
    for (int size = mSize - 1; size <= mSize; ++size) {
      long choose = 1;
      for (int q = size; q >= p; --q) {
        final long[] f = mFactor[size == mSize ? mSize + p : p][q];
        for (int h = 0; h <= p; ++h) {
          f[h] = hit[size - q][h] * choose;
        }
        choose = choose * (q - 1) / (size - q + 1);
      }
    }
  }

  // Count each compatible subset of nonprincipal filters once. The remaining
  // positions are filled with principal filters, using the precomputed factors.
  private void finish(final int p, final int q, final int[] filters, final int len, final int missing, final long mult) {
    final int r = Integer.bitCount(missing);
    mShort = Math.addExact(mShort, mult * mFactor[p][q][r]);
    mFull = Math.addExact(mFull, mult * mFactor[mSize + p][q][r]);
    if (q == mSize - 1) {
      int count = 0;
      for (int i = 0; i < len; ++i) {
        if ((filters[i] & missing) == missing) {
          ++count;
        }
      }
      mFull = Math.addExact(mFull, count * mult * q);
      return;
    }
    final int[] next = mCompatible[q];
    for (int i = 0; i < len; ++i) {
      final int s = filters[i];
      int t = 0;
      for (int j = 0; j < i; ++j) {
        if (principal(filters[j] & s)) {
          next[t++] = filters[j];
        }
      }
      finish(p, q + 1, next, t, missing & ~s, mult * q);
    }
  }

  // A last pair of atoms has a join j. Each old atom other than j is above
  // exactly one of the new pair. Two old atoms must choose the same side if
  // their join is not above j. Conversely such a colouring determines the
  // upper sets: take the upsets of each colour together with the filter at j.
  private long pair(final int p, final int first) {
    if (p == first + 1) {
      return 2L * p - 1;
    }
    if (p == first + 2) {
      final int z = last(mUp[first] & mUp[first + 1]);
      return 2L * p + 2L * (Integer.bitCount(mDown[z]) - 2);
    }
    if (p == first + 3) {
      // For three vertices the number of components depends only on the edge count.
      final int x = mDown[last(mUp[first] & mUp[first + 1])];
      final int y = mDown[last(mUp[first] & mUp[first + 2])];
      final int z = mDown[last(mUp[first + 1] & mUp[first + 2])];
      final int all = x & y & z;
      final int pairs = (x & y) | (y & z) | (x & z);
      final int mask = (1 << first) - 1;
      return 2L * p - 3 + Integer.bitCount(pairs) + Integer.bitCount(pairs & mask) + 2L * (Integer.bitCount(all) + Integer.bitCount(all & mask));
    }
    long t = 0;
    for (int j = 0; j < p; ++j) {
      int k = p - first;
      for (int a = first; a < p; ++a) {
        mComponent[a] = 1 << a;
      }
      for (int a = first; a < p; ++a) {
        for (int b = a + 1; b < p; ++b) {
          if ((mComponent[a] & mComponent[b]) == 0 && (mUp[a] & mUp[b] & ~mUp[j]) != 0) {
            --k;
            final int mask = mComponent[a] | mComponent[b];
            for (int u = mask; u != 0; u &= u - 1) {
              mComponent[Integer.numberOfTrailingZeros(u)] = mask;
            }
          }
        }
      }
      t += 1L << (j >= first ? k - 1 : k);
    }
    return t;
  }

  // A filter on the old lattice extends across the new layer. A new atom
  // must be included if two elements of the filter now meet there; it can
  // only be included if its entire strict upper set is already present.
  private int extend(final int p, final int q, final int count) {
    final int[] out = mFilters[q];
    int n = 0;
    outer:
    for (int i = 0; i < count; ++i) {
      final int s = mFilters[p][i];
      int force = 0;
      int optional = 0;
      for (int h = p; h < q; ++h) {
        final int u = mUp[h] ^ (1 << h);
        final int v = u & s;
        if (v == u) {
          if (principal(u)) {
            optional |= 1 << h;
          } else {
            force |= 1 << h;
          }
        } else if (!principal(v)) {
          continue outer;
        }
      }
      for (int mask = optional; ; mask = (mask - 1) & optional) {
        out[n++] = s | force | mask;
        if (mask == 0) {
          break;
        }
      }
    }
    return n;
  }

  private void terminal(final int p, final int count, final int missing, final long weight) {
    final int[] filters = mFilters[p];
    int t = 0;
    for (int i = 0; i < count; ++i) {
      if (!principal(filters[i])) {
        final int s = filters[i];
        filters[i] = filters[t];
        filters[t++] = s;
      }
    }
    if (p < SPLIT && mIndex != 0) {
      return;
    }
    mShort = 0;
    mFull = 0;
    finish(p, p, filters, t, missing, 1);
    if (p < mSize - 2) {
      add(mSize - 1, Math.multiplyExact(weight, mShort));
    }
    add(mSize, Math.multiplyExact(weight, mFull));
  }

  // Removing all atoms is unique. Add them in filter order, weighting
  // by assignments of labels and dividing out repetitions of equal filters.
  private void layer(final int p, final int count, final int begin, final int q, final int missing, final long weight, final int same) {
    if (p == q) {
      terminal(p, count, missing, weight);
    } else if (missing == 0 && (p >= SPLIT || q < SPLIT || mOrdinal++ % mStride == mIndex)) {
      if (q - p >= 2 && (q >= SPLIT || mIndex == 0)) {
        add(q, weight);
      }
      if (q == mSize - 2) {
        add(mSize, weight * pair(q, p) * (mSize - 2) * (mSize - 1) / 2);
      } else {
        layer(q, extend(p, q, count), 0, q, (1 << q) - (1 << p), weight, 0);
      }
    }
    if (q == mSize - 2) {
      return;
    }
    for (int i = begin; i < count; ++i) {
      final int s = mFilters[p][i];
      if (q == mSize - 3 && (missing & ~s) != 0) {
        continue;
      }
      int h = p;
      while (h < q && principal(mUp[h] & s)) {
        ++h;
      }
      if (h == q) {
        final int repeats = i == begin ? same + 1 : 1;
        mUp[q] = s | (1 << q);
        mDown[q] = 1 << q;
        for (int mask = s; mask != 0; mask &= mask - 1) {
          mDown[Integer.numberOfTrailingZeros(mask)] |= 1 << q;
        }
        layer(p, count, i, q + 1, missing & ~s, weight * q / repeats, repeats);
        for (int mask = s; mask != 0; mask &= mask - 1) {
          mDown[Integer.numberOfTrailingZeros(mask)] ^= 1 << q;
        }
      }
    }
  }

  private Z run() {
    layer(1, 1, 0, 1, 1, 1, 0);
    // A single atom below the old lattice can receive any internal label.
    Z sum = Z.ZERO;
    for (int i = 1; i <= mSize; ++i) {
      sum = sum.multiply(i - 1).add(mTotal[i]).add(mPartial[i]);
    }
    return sum.multiply(mSize).multiply(mSize + 1);
  }

  // Disjoint subtrees of the enumeration, for independent verification.
  static Z count(final int n, final int index, final int stride) {
    return new LabelledLattices(n, index, stride).run();
  }

  /**
   * Count lattices on a labelled set.
   * @param n number of elements, at most 17
   * @return the number of lattices
   */
  public static Z count(final int n) {
    if (n < 0 || n > 17) {
      throw new IllegalArgumentException();
    }
    return n < 4 ? Functions.FACTORIAL.z(n) : count(n, 0, 1);
  }
}
