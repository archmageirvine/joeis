package irvine.math.group;

import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.api.Matrix;
import irvine.math.matrix.SmallDenseMatrix;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

/**
 * Isomorphism classes of finite rings by enumeration of bilinear products.
 * @author Gregory Morse
 */
public final class FiniteRingCounts {

  /** Conditions imposed on the ring. */
  public enum Type {
    /** All associative rings. */
    ALL,
    /** Commutative rings. */
    COMMUTATIVE,
    /** Rings isomorphic to their opposites. */
    SELF_CONVERSE,
    /** Rings with identity. */
    UNITAL,
    /** Commutative rings with identity. */
    COMMUTATIVE_UNITAL,
    /** Rings not necessarily associative. */
    UNRESTRICTED
  }

  private static final class Counts {
    private Z mAll = Z.ZERO;
    private Z mCommutative = Z.ZERO;
    private Z mSelfConverse = Z.ZERO;
  }

  private static final Map<Integer, Counts> ALL = new ConcurrentHashMap<>();
  private static final Map<Integer, Counts> UNITAL = new ConcurrentHashMap<>();
  private static final Map<Integer, Counts> UNRESTRICTED = new ConcurrentHashMap<>();

  private final int mPrime;
  private final boolean mUnit;
  private final boolean mAssociative;
  private final Counts mCounts;
  private final int mRank;
  private final int[] mOrder;
  private final int[] mStride;
  private final int[][] mDigit;
  private final int[][] mAdd;
  private final int[][] mTimes;
  private final int[] mProduct;
  private final int[] mPairs;
  private final int[] mImage;
  private final int[] mInverse;
  private final int[] mForced;
  private int mTop = 0;

  private FiniteRingCounts(final int prime, final int[] partition, final boolean unit, final boolean associative, final Counts counts) {
    mPrime = prime;
    mUnit = unit;
    mAssociative = associative;
    mCounts = counts;
    mRank = partition.length;
    mOrder = new int[mRank];
    mStride = new int[mRank + 1];
    mStride[0] = 1;
    // Mixed-radix encoding of the additive group, largest factors first.
    for (int i = 0; i < mRank; ++i) {
      mOrder[i] = Z.valueOf(prime).pow(partition[i]).intValueExact();
      mStride[i + 1] = mStride[i] * mOrder[i];
    }
    final int n = mStride[mRank];
    mDigit = new int[n][mRank];
    mAdd = new int[n][n];
    mTimes = new int[mOrder[0] + 1][n];
    for (int i = 0; i < n; ++i) {
      for (int j = 0; j < mRank; ++j) {
        mDigit[i][j] = i / mStride[j] % mOrder[j];
      }
    }
    for (int i = 0; i < n; ++i) {
      for (int j = 0; j < n; ++j) {
        for (int k = 0; k < mRank; ++k) {
          mAdd[i][j] += mStride[k] * ((mDigit[i][k] + mDigit[j][k]) % mOrder[k]);
        }
      }
    }
    for (int i = 1; i < mTimes.length; ++i) {
      for (int j = 0; j < n; ++j) {
        mTimes[i][j] = mAdd[j][mTimes[i - 1][j]];
      }
    }
    mProduct = new int[mRank * mRank];
    Arrays.fill(mProduct, -1);
    mPairs = new int[mProduct.length];
    mForced = new int[mProduct.length];
    int s = 0;
    for (int i = 0; i < mRank; ++i) {
      // The identity has maximal additive order, so it can be taken
      // as the first generator by an additive automorphism.
      if (unit) {
        mProduct[i] = mStride[i];
        mProduct[i * mRank] = mStride[i];
      }
      mPairs[s++] = i * mRank + i;
      for (int j = 0; j < i; ++j) {
        mPairs[s++] = j * mRank + i;
        mPairs[s++] = i * mRank + j;
      }
    }
    mImage = new int[n];
    mInverse = new int[n];
    Arrays.fill(mInverse, -1);
    mInverse[0] = 0;
  }

  private int multiply(final int a, final int b, final int rank) {
    int v = 0;
    for (int i = 0; i < rank; ++i) {
      if (mDigit[a][i] != 0) {
        int w = 0;
        for (int j = 0; j < rank; ++j) {
          if (mDigit[b][j] != 0) {
            w = mAdd[w][mTimes[mDigit[b][j]][mProduct[i * mRank + j]]];
          }
        }
        v = mAdd[v][mTimes[mDigit[a][i]][w]];
      }
    }
    return v;
  }

  // Search for a lexicographically smaller table under change of
  // additive generators. For the opposite ring, seek equality instead.
  private boolean witness(final int k, final int rank, final int start, final boolean opposite) {
    for (int pos = start; pos < rank * rank; ++pos) {
      final int slot = mPairs[pos];
      final int i = slot / mRank;
      final int j = slot % mRank;
      if (i < k && j < k) {
        final int a = mImage[mStride[i]];
        final int b = mImage[mStride[j]];
        final int t = mInverse[opposite ? multiply(b, a, rank) : multiply(a, b, rank)];
        if (t >= 0) {
          if (t != mProduct[slot]) {
            return !opposite && t < mProduct[slot];
          }
          continue;
        }
        if (mProduct[slot] < mStride[k]) {
          return false;
        }
      }
      // Choose the next image. Its cyclic subgroup must have the
      // required order and meet the previous span only at zero.
      final int end = mUnit && k == 0 ? 2 : mStride[k < rank ? rank : mRank];
      for (int v = 1; v < end; ++v) {
        if (mTimes[mOrder[k]][v] == 0 && mInverse[mTimes[mOrder[k] / mPrime][v]] < 0) {
          for (int t = mStride[k]; t < mStride[k + 1]; ++t) {
            mImage[t] = mAdd[mImage[t - mStride[k]]][v];
            mInverse[mImage[t]] = t;
          }
          final boolean found = witness(k + 1, rank, pos, opposite);
          for (int t = mStride[k]; t < mStride[k + 1]; ++t) {
            mInverse[mImage[t]] = -1;
          }
          if (found) {
            return true;
          }
        }
      }
      return false;
    }
    return opposite;
  }
  // Check (e_i e_j)e_k = e_i(e_j e_k). When a single undetermined
  // product occurs with coefficient +/-1, set it and iterate.
  private boolean propagate() {
    int before;
    do {
      before = mTop;
      for (int i = 0; i < mRank; ++i) {
        for (int j = 0; j < mRank; ++j) {
          final int a = mProduct[i * mRank + j];
          if (a < 0) {
            continue;
          }
          next:
          for (int k = 0; k < mRank; ++k) {
            final int b = mProduct[j * mRank + k];
            if (b < 0) {
              continue;
            }
            int left = 0;
            int right = 0;
            int slot = -1;
            int coeff = 0;
            for (int t = 0; t < mRank; ++t) {
              if (mDigit[a][t] != 0) {
                final int v = t * mRank + k;
                if (mProduct[v] < 0) {
                  if (slot != -1 && slot != v) {
                    continue next;
                  }
                  slot = v;
                  coeff += mDigit[a][t];
                } else {
                  left = mAdd[left][mTimes[mDigit[a][t]][mProduct[v]]];
                }
              }
              if (mDigit[b][t] != 0) {
                final int v = i * mRank + t;
                if (mProduct[v] < 0) {
                  if (slot != -1 && slot != v) {
                    continue next;
                  }
                  slot = v;
                  coeff -= mDigit[b][t];
                } else {
                  right = mAdd[right][mTimes[mDigit[b][t]][mProduct[v]]];
                }
              }
            }
            if (coeff == 0 && left != right) {
              return false;
            }
            if (Math.abs(coeff) == 1) {
              final int[] neg = mTimes[mOrder[0] - 1];
              final int value = coeff == 1 ? mAdd[right][neg[left]] : mAdd[left][neg[right]];
              if (mTimes[mOrder[Math.max(slot / mRank, slot % mRank)]][value] != 0) {
                return false;
              }
              mProduct[slot] = value;
              mForced[mTop++] = slot;
            }
          }
        }
      }
    } while (mTop != before);
    return true;
  }

  private boolean commutative() {
    for (int i = 0; i < mRank; ++i) {
      for (int j = 0; j < i; ++j) {
        if (mProduct[i * mRank + j] != mProduct[j * mRank + i]) {
          return false;
        }
      }
    }
    return true;
  }

  private void search(final int pos, final int rank) {
    // At every completed leading block, prune using automorphisms
    // preserving its span. At full rank this tests the entire orbit.
    if (rank * rank == pos) {
      if (witness(0, rank, 0, false)) {
        return;
      }
      if (rank == mRank) {
        mCounts.mAll = mCounts.mAll.add(1);
        if (mAssociative) {
          final boolean commutative = commutative();
          if (commutative) {
            mCounts.mCommutative = mCounts.mCommutative.add(1);
          }
          if (!mUnit && (commutative || witness(0, rank, 0, true))) {
            mCounts.mSelfConverse = mCounts.mSelfConverse.add(1);
          }
        }
      } else {
        search(pos, rank + 1);
      }
      return;
    }
    final int slot = mPairs[pos];
    if (mProduct[slot] >= 0) {
      search(pos + 1, rank);
    } else {
      for (int v = 0; v < mDigit.length; ++v) {
        // Both additive orders must annihilate this product.
        if (mTimes[mOrder[rank - 1]][v] == 0) {
          mProduct[slot] = v;
          final int top = mTop;
          if (!mAssociative || propagate()) {
            search(pos + 1, rank);
          }
          while (mTop > top) {
            mProduct[mForced[--mTop]] = -1;
          }
        }
      }
      mProduct[slot] = -1;
    }
  }

  // For elementary additive groups and unrestricted multiplication,
  // count orbits by Burnside. The condition g B(x,y) = B(gx,gy)
  // is a linear system on the r^3 structure constants of B.
  private static Z unrestricted(final int p, final int r) {
    final GaloisField field = new GaloisField(p);
    final GeneralLinearGroup<Z> group = new GeneralLinearGroup<>(r, field);
    final int dim = r * r * r;
    final MatrixField<Z> matrices = new MatrixField<>(dim, field);
    Z fixed = Z.ZERO;
    for (final Matrix<Z> g : group) {
      final Matrix<Z> m = new SmallDenseMatrix<>(dim, dim, Z.ZERO);
      for (int i = 0; i < r; ++i) {
        for (int j = 0; j < r; ++j) {
          for (int k = 0; k < r; ++k) {
            final int row = (i * r + j) * r + k;
            for (int a = 0; a < r; ++a) {
              m.set(row, (i * r + j) * r + a, g.get(k, a));
            }
            for (int a = 0; a < r; ++a) {
              for (int b = 0; b < r; ++b) {
                final int col = (a * r + b) * r + k;
                m.set(row, col, field.subtract(m.get(row, col), field.multiply(g.get(a, i), g.get(b, j))));
              }
            }
          }
        }
      }
      fixed = fixed.add(Z.valueOf(p).pow(dim - matrices.rank(m)));
    }
    return fixed.divide(group.size());
  }

  private static Counts census(final int p, final int e, final boolean unit, final boolean associative) {
    final Counts counts = new Counts();
    final IntegerPartition partitions = new IntegerPartition(e);
    int[] partition;
    while ((partition = partitions.next()) != null) {
      if (!associative && partition.length == e) {
        counts.mAll = counts.mAll.add(unrestricted(p, e));
      } else {
        new FiniteRingCounts(p, partition, unit, associative, counts).search(0, 1);
      }
    }
    return counts;
  }

  /**
   * Count rings up to isomorphism. The primary components annihilate
   * one another, and all the conditions are componentwise.
   * @param n order of the ring
   * @param type condition to impose
   * @return number of rings
   */
  public static Z count(final int n, final Type type) {
    final boolean unit = type == Type.UNITAL || type == Type.COMMUTATIVE_UNITAL;
    final boolean associative = type != Type.UNRESTRICTED;
    final Map<Integer, Counts> cache = unit ? UNITAL : associative ? ALL : UNRESTRICTED;
    Z result = Z.ONE;
    final FactorSequence fs = Jaguar.factor(n);
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      if (e == 1) {
        // On a cyclic group of prime order the product is either
        // zero or, after rescaling the generator, ordinary multiplication.
        if (!unit) {
          result = result.multiply2();
        }
      } else {
        final Counts c = cache.computeIfAbsent(p.pow(e).intValueExact(), k -> census(p.intValueExact(), e, unit, associative));
        result = result.multiply(type == Type.SELF_CONVERSE ? c.mSelfConverse : type == Type.COMMUTATIVE || type == Type.COMMUTATIVE_UNITAL ? c.mCommutative : c.mAll);
      }
    }
    return result;
  }
}
