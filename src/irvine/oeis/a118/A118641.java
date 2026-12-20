package irvine.oeis.a118;

import java.util.ArrayList;
import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.util.Permutation;

/**
 * A118641 Number of nonisomorphic finite non-associative, invertible loops of order n.
 * @author Georg Fischer
 */
public class A118641 extends AbstractSequence {

  private int mN = 4;
  private int[][] mTable;
  private int[] mCols;
  private final ArrayList<int[]> mRelabelings = new ArrayList<>();

  /** Construct the sequence. */
  public A118641() {
    super(5);
  }

  private boolean canonical() {
    outer:
    for (final int[] p : mRelabelings) {
      for (int i = 1; i < mN; ++i) {
        for (int j = 1; j < mN; ++j) {
          final int a = mTable[i][j];
          final int b = p[mN + mTable[p[i]][p[j]]];
          if (a != b) {
            if (a < b) {
              return false;
            }
            continue outer;
          }
        }
      }
    }
    return true;
  }

  private boolean associative() {
    for (int i = 1; i < mN; ++i) {
      for (int j = 1; j < mN; ++j) {
        for (int k = 1; k < mN; ++k) {
          if (mTable[mTable[i][j]][k] != mTable[i][mTable[j][k]]) {
            return false;
          }
        }
      }
    }
    return true;
  }

  private long search(final int i, final int j, final int used) {
    if (i == mN) {
      return canonical() && !associative() ? 1 : 0;
    }
    if (j == mN) {
      return search(i + 1, 1, 1 | (1 << (i + 1)));
    }
    if (mTable[i][j] == 0) {
      return search(i, j + 1, used);
    }
    long count = 0;
    for (int choices = ((1 << mN) - 1) & ~(used | mCols[j]); choices != 0; choices &= choices - 1) {
      final int bit = Integer.lowestOneBit(choices);
      mTable[i][j] = Integer.numberOfTrailingZeros(bit);
      mCols[j] |= bit;
      count += search(i, j + 1, used | bit);
      mCols[j] ^= bit;
    }
    return count;
  }

  @Override
  public Z next() {
    if (++mN > 9) {
      throw new UnsupportedOperationException();
    }
    mTable = new int[mN][mN];
    mCols = new int[mN];
    final int[] inv = new int[mN];
    long count = 0;
    // The positions of the identity form an involution. Fix one per cycle type.
    for (int pairs = 0; 2 * pairs < mN; ++pairs) {
      for (int i = 1; i < mN; ++i) {
        inv[i] = i > 2 * pairs ? i : ((i - 1) ^ 1) + 1;
        Arrays.fill(mTable[i], -1);
        mTable[i][inv[i]] = 0;
        mTable[i][0] = i;
        mTable[0][i] = i;
        mCols[i] = 1 | (1 << i);
      }
      // Only relabelings commuting with this involution remain.
      mRelabelings.clear();
      final Permutation perm = new Permutation(mN);
      int[] p;
      outer:
      while ((p = perm.next()) != null && p[0] == 0) {
        for (int i = 1; i < mN; ++i) {
          if (p[inv[i]] != inv[p[i]]) {
            continue outer;
          }
        }
        final int[] map = Arrays.copyOf(p, 2 * mN);
        for (int i = 0; i < mN; ++i) {
          map[mN + p[i]] = i;
        }
        mRelabelings.add(map);
      }
      count += search(1, 1, 3);
    }
    return Z.valueOf(count);
  }
}
