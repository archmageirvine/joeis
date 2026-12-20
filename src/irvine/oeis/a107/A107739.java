package irvine.oeis.a107;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.Permutation;

/**
 * A107739 Number of (completed) sudokus (or Sudokus) of size n^2 X n^2.
 * @author Georg Fischer
 */
public class A107739 extends Sequence0 {

  // Store at most three column masks per block; a 2-by-2 block is padded with zero.
  private int mN = -1;
  private int mAll;
  private final List<int[]> mParts = new ArrayList<>();
  private int[] mIndex;
  private int[][] mNormalize;
  private int[][] mBands;

  // A block is a partition of the symbols into unordered column sets.
  private int index(final int a, final int b, final int c) {
    final int lo = Math.min(a, Math.min(b, c));
    final int hi = Math.max(a, Math.max(b, c));
    return mIndex[(lo << 9) | hi];
  }

  private int[] action(final int[] p) {
    final int[] image = new int[mAll + 1];
    for (int i = 1; i <= mAll; ++i) {
      image[i] = image[i & (i - 1)] | (1 << p[Integer.numberOfTrailingZeros(i)]);
    }
    final int[] res = new int[mParts.size()];
    int i = 0;
    for (final int[] part : mParts) {
      res[i++] = index(image[part[0]], image[part[1]], image[part[2]]);
    }
    return res;
  }

  // Count ways of assigning the symbols in each column to distinct rows.
  private long fill(final int[] columns, final int[] rows, final int col, final int row) {
    if (col == columns.length) {
      return 1;
    }
    if (row == mN) {
      return fill(columns, rows, col + 1, 0);
    }
    long sum = 0;
    for (int t = columns[col] & ~rows[row]; t != 0; t &= t - 1) {
      final int bit = Integer.lowestOneBit(t);
      rows[row] ^= bit;
      columns[col] ^= bit;
      sum += fill(columns, rows, col, row + 1);
      columns[col] ^= bit;
      rows[row] ^= bit;
    }
    return sum;
  }

  // For a fixed top block, enumerate the ordered column sets of the
  // second block below it. The last block is then forced.
  private List<int[]> below(final int[] top) {
    final List<int[]> res = new ArrayList<>();
    for (int i = 0; i < mParts.size(); ++i) {
      final int[] part = mParts.get(i);
      final Permutation order = new Permutation(mN);
      int[] p;
      while ((p = order.next()) != null) {
        final int a = part[p[0]];
        final int b = part[p[1]];
        final int c = mN == 3 ? part[p[2]] : 0;
        if (((a & top[0]) | (b & top[1]) | (c & top[2])) == 0) {
          res.add(new int[]{i, mN == 2 ? 0 : index(mAll ^ a ^ top[0], mAll ^ b ^ top[1], mAll ^ c ^ top[2])});
        }
      }
    }
    return res;
  }

  private int band(final int a, final int b, final int c) {
    return mBands[mNormalize[a][b]][mNormalize[a][c]];
  }

  private long complete(final int b, final int c) {
    final List<int[]> left = below(mParts.get(0));
    final List<int[]> middle = below(mParts.get(b));
    final List<int[]> right = mN == 2 ? Collections.singletonList(new int[2]) : below(mParts.get(c));
    long sum = 0;
    for (final int[] x : left) {
      for (final int[] y : middle) {
        for (final int[] z : right) {
          final long ways = band(x[0], y[0], mN == 2 ? x[0] : z[0]);
          sum += mN == 2 ? ways : ways * band(x[1], y[1], z[1]);
        }
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mN <= 1) {
      return Z.ONE;
    }
    if (mN > 3) {
      throw new UnsupportedOperationException();
    }
    mAll = (1 << (mN * mN)) - 1;
    mIndex = new int[1 << 18];
    mParts.clear();
    for (int a = 1; a < mAll; ++a) {
      for (int b = a + 1; b < mAll; ++b) {
        final int c = mAll ^ a ^ b;
        if ((a & b) == 0 && Integer.bitCount(a) == mN && Integer.bitCount(b) == mN && (mN == 2 || b < c)) {
          mIndex[(Math.min(a, c) << 9) | Math.max(b, c)] = mParts.size();
          mParts.add(new int[]{a, b, c});
        }
      }
    }
    final int size = mParts.size();
    mNormalize = new int[size][];
    mBands = new int[size][size];
    final List<int[]> stabilizer = new ArrayList<>();
    final Permutation perm = new Permutation(mN * mN);
    int[] p;
    while ((p = perm.next()) != null) {
      final int[] first = new int[3];
      for (int i = 0; i < p.length; ++i) {
        first[i / mN] |= 1 << p[i];
      }
      final int k = index(first[0], first[1], first[2]);
      if (k == 0) {
        stabilizer.add(action(p));
      }
      if (mNormalize[k] == null) {
        final int[] inverse = new int[p.length];
        for (int i = 0; i < p.length; ++i) {
          inverse[p[i]] = i;
        }
        mNormalize[k] = action(inverse);
      }
    }
    // Normalize the first block by relabeling. Only one representative
    // of each orbit under its stabilizer needs a separate band count.
    final List<int[]> reps = new ArrayList<>();
    for (int b = 0; b < size; ++b) {
      for (int c = 0; c < (mN == 2 ? 1 : size); ++c) {
        if (mBands[b][c] == 0) {
          final int[] columns = new int[mN * mN];
          System.arraycopy(mParts.get(0), 0, columns, 0, mN);
          System.arraycopy(mParts.get(b), 0, columns, mN, mN);
          if (mN == 3) {
            System.arraycopy(mParts.get(c), 0, columns, 2 * mN, mN);
          }
          final int ways = Math.toIntExact(fill(columns, new int[mN], 0, 0));
          int mult = 0;
          for (final int[] map : stabilizer) {
            if (mBands[map[b]][map[c]] == 0) {
              mBands[map[b]][map[c]] = ways;
              ++mult;
            }
          }
          reps.add(new int[]{b, c, mult});
        }
      }
    }
    Z sum = Z.ZERO;
    for (final int[] rep : reps) {
      sum = sum.add(Z.valueOf(complete(rep[0], rep[1])).multiply(rep[2]).multiply(mBands[rep[0]][rep[1]]));
    }
    // Restore the choice of the first partition and the column orders.
    return sum.multiply(size).multiply(Functions.FACTORIAL.z(mN).pow(mN));
  }
}
