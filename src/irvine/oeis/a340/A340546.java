package irvine.oeis.a340;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A340546 Number of main classes of diagonal Latin squares of order 2n that contain a one-plane symmetric square.
 * @author Georg Fischer
 */
public class A340546 extends Sequence1 implements DirectSequence {

  private int mIndex;
  private int mN;
  private int[][] mSquare;
  private int[] mColumns;
  private int[] mRows;
  private boolean[] mDiagonal;
  private final List<int[]> mPermutations = new ArrayList<>();
  private final List<List<int[]>> mPrefixes = new ArrayList<>();
  private int[] mRename;
  private Z mCount;

  // Simultaneous row and column permutations preserving the two diagonals
  // commute with reversal. A separate column reversal just relabels symbols.
  private void permutations(final int[] p, final boolean[] used, final int k) {
    if (2 * k == mN) {
      mPermutations.add(p.clone());
      mPrefixes.get(Math.max(p[0], p[1])).add(mPermutations.get(mPermutations.size() - 1));
      return;
    }
    for (int j = 0; j < mN; ++j) {
      if (!used[j]) {
        final int r = mN - 1 - j;
        used[j] = true;
        used[r] = true;
        p[k] = j;
        p[mN - 1 - k] = r;
        permutations(p, used, k + 1);
        used[j] = false;
        used[r] = false;
      }
    }
  }

  private boolean minimal(final List<int[]> permutations, final boolean transpose, final int rows) {
    for (final int[] p : permutations) {
      // The normalized image starts its second row with 1 exactly when
      // its first two off-diagonal entries agree. It cannot start with 0.
      if (mSquare[p[0]][p[1]] != mSquare[p[1]][p[0]]) {
        if (mSquare[1][0] == 1) {
          continue;
        }
      } else if (mSquare[1][0] != 1) {
        return false;
      }
      // Normalize the first row of the image to 0,1,...,mN-1.
      for (int j = 0; j < mN; ++j) {
        mRename[transpose ? mSquare[p[j]][p[0]] : mSquare[p[0]][p[j]]] = j;
      }
      boolean larger = false;
      for (int i = 1; i < rows && !larger; ++i) {
        for (int j = 0; j < mN; ++j) {
          final int x = mRename[transpose ? mSquare[p[j]][p[i]] : mSquare[p[i]][p[j]]];
          if (x != mSquare[i][j]) {
            if (x < mSquare[i][j]) {
              return false;
            }
            larger = true;
            break;
          }
        }
      }
    }
    return true;
  }

  private boolean doublySymmetric() {
    // The last row determines the symbol permutation for row reversal.
    final int[] map = mSquare[mN - 1];
    for (int i = 1; i < mN; ++i) {
      for (int j = 0; j < mN; ++j) {
        if (map[mSquare[i][j]] != mSquare[mN - 1 - i][j]) {
          return false;
        }
      }
    }
    return true;
  }

  private void search(final int i, final int column) {
    if (i == mN) {
      // Only a doubly symmetric square can have another horizontal
      // representative obtained by transposition.
      if (minimal(mPermutations, false, mN) && (!doublySymmetric() || minimal(mPermutations, true, mN))) {
        mCount = mCount.add(1);
      }
      return;
    }
    // Fill the most constrained pair (on both diagonals) first.
    final int first = Math.min(i, mN - 1 - i);
    final int j = column == 0 ? first : column == first ? 0 : column;
    final int k = mN - 1 - j;
    final int free = ((1 << mN) - 1) & ~(mColumns[j] | mRows[i]);
    for (int bits = free; bits != 0; bits &= bits - 1) {
      final int x = Integer.numberOfTrailingZeros(bits);
      final int y = mN - 1 - x;
      final int d = i == j ? x : i == k ? y : -1;
      if (d < 0 || !mDiagonal[d]) {
        mSquare[i][j] = x;
        mSquare[i][k] = y;
        mRows[i] ^= (1 << x) | (1 << y);
        mColumns[j] ^= 1 << x;
        if (d >= 0) {
          mDiagonal[d] = true;
        }
        if (column + 1 == mN / 2) {
          // Reject a smaller image as soon as both of its first rows are known.
          if (minimal(mPrefixes.get(i), false, 2)) {
            search(i + 1, 0);
          }
        } else {
          search(i, column + 1);
        }
        if (d >= 0) {
          mDiagonal[d] = false;
        }
        mColumns[j] ^= 1 << x;
        mRows[i] ^= (1 << x) | (1 << y);
      }
    }
  }

  @Override
  public Z a(final long n) {
    if (n < 1 || n > 4) {
      throw new UnsupportedOperationException("no further terms known");
    }
    mN = Math.multiplyExact(2, Math.toIntExact(n));
    mSquare = new int[mN][mN];
    mColumns = new int[mN / 2];
    mRows = new int[mN];
    mDiagonal = new boolean[mN];
    mRename = new int[mN];
    mPermutations.clear();
    mPrefixes.clear();
    for (int i = 0; i < mN; ++i) {
      mPrefixes.add(new ArrayList<>());
    }
    permutations(new int[mN], new boolean[mN], 0);
    // Horizontal symmetry forces complementary opposite entries. Thus only
    // the left half and the main diagonal need distinctness checks.
    for (int j = 0; j < mN; ++j) {
      mSquare[0][j] = j;
      if (j < mN / 2) {
        mColumns[j] = 1 << j;
      }
    }
    mDiagonal[0] = true;
    mCount = Z.ZERO;
    search(1, 0);
    return mCount;
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z next() {
    return a(++mIndex);
  }
}
