package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.util.Permutation;

/**
 * Classify finite binary operations under simultaneous relabeling of inputs and output.
 * @author Gregory Morse
 */
public class BinaryOperationSequence extends AbstractSequence {

  protected static final int ASSOCIATIVE = 1;
  protected static final int ANTI_ASSOCIATIVE = 2;
  protected static final int COMMUTATIVE = 4;
  protected static final int ANTI_COMMUTATIVE = 8;

  protected enum Output {
    LABELED, CLASSES, BY_SIZE
  }

  private final int mRequired;
  private final int mExcluded;
  private final Output mOutput;
  private int mN;
  private Z[] mRow = new Z[0];
  private int mIndex = 0;

  /**
   * Construct the sequence.
   * @param offset first order
   * @param required properties that must hold
   * @param excluded properties that must fail
   * @param output how to count the operations
   */
  protected BinaryOperationSequence(final int offset, final int required, final int excluded, final Output output) {
    super(offset);
    mN = offset;
    mRequired = required;
    mExcluded = excluded;
    mOutput = output;
  }

  private final class Search {
    private final int mOrder;
    private final int[][] mTable;
    private final int[] mX;
    private final int[] mY;
    private final Z[] mSizes;
    private final Z[] mCounts;
    private final List<int[]> mPermutations = new ArrayList<>();

    private Search(final int n) {
      mOrder = n;
      mTable = new int[n][n];
      mX = new int[n * n];
      mY = new int[n * n];
      // Start with the diagonal, then fill opposite entries together.
      int k = n;
      for (int i = 0; i < n; ++i) {
        Arrays.fill(mTable[i], -1);
        mX[i] = i;
        mY[i] = i;
        for (int j = 0; j < i; ++j) {
          mX[k] = i;
          mY[k++] = j;
          mX[k] = j;
          mY[k++] = i;
        }
      }
      final Permutation perm = new Permutation(n);
      int[] p;
      while ((p = perm.next()) != null) {
        final int[] relabel = Arrays.copyOf(p, 2 * n);
        for (int j = 0; j < n; ++j) {
          relabel[n + p[j]] = j;
        }
        mPermutations.add(relabel);
      }
      mSizes = Jaguar.factor(Functions.FACTORIAL.z(n)).divisorsSorted();
      mCounts = new Z[mSizes.length];
      Arrays.fill(mCounts, Z.ZERO);
    }

    // Choose one representative of each diagonal map under conjugation.
    private int diagonal() {
      int count = 0;
      for (int j = 0; j < mPermutations.size(); ++j) {
        final int[] p = mPermutations.get(j);
        int cmp = 0;
        for (int i = 0; i < mOrder && cmp == 0; ++i) {
          cmp = Integer.compare(p[mOrder + mTable[p[i]][p[i]]], mTable[i][i]);
        }
        if (cmp < 0) {
          return 0;
        }
        if (cmp == 0) {
          Collections.swap(mPermutations, j, count++);
        }
      }
      return count;
    }

    // Only the new cell and its preimage can invalidate a surviving permutation.
    private int restrict(final int size, final int x, final int y, final int v) {
      int count = 0;
      for (int j = 0; j < size; ++j) {
        final int[] p = mPermutations.get(j);
        final int image = mTable[p[x]][p[y]];
        final int preimage = mTable[p[mOrder + x]][p[mOrder + y]];
        if ((image < 0 || p[v] == image) && (preimage < 0 || p[mOrder + v] == preimage)) {
          Collections.swap(mPermutations, j, count++);
        }
      }
      return count;
    }

    private int check(final int flags) {
      int mask = flags;
      for (int i = 0; i < mOrder; ++i) {
        for (int j = 0; j < mOrder; ++j) {
          final int ij = mTable[i][j];
          if (ij >= 0) {
            for (int k = 0; k < mOrder; ++k) {
              final int jk = mTable[j][k];
              if (jk >= 0 && mTable[ij][k] >= 0 && mTable[i][jk] >= 0) {
                mask &= mTable[ij][k] == mTable[i][jk] ? ~ANTI_ASSOCIATIVE : ~ASSOCIATIVE;
                if ((mask & (ASSOCIATIVE | ANTI_ASSOCIATIVE)) == 0) {
                  return mask;
                }
              }
            }
          }
        }
      }
      return mask;
    }

    private void search(final int pos, final int flags, final int size, final Z weight) {
      if ((flags & mRequired) != mRequired) {
        return;
      }
      final int stabilizer = pos == mOrder ? diagonal() : size;
      if (stabilizer == 0) {
        return;
      }
      final Z multiplicity = pos == mOrder ? Z.valueOf(mPermutations.size() / stabilizer) : weight;
      if (pos == mX.length) {
        if ((flags & mExcluded) == 0) {
          final int k = Arrays.binarySearch(mSizes, Z.valueOf(mPermutations.size() / stabilizer));
          mCounts[k] = mCounts[k].add(multiplicity);
        }
        return;
      }
      // With trivial stabilizer and all tests settled, count every completion at once.
      if (pos >= mOrder && stabilizer == 1 && flags == 0) {
        final int last = mCounts.length - 1;
        mCounts[last] = mCounts[last].add(multiplicity.multiply(Z.valueOf(mOrder).pow(mX.length - pos)));
        return;
      }
      final int x = mX[pos];
      final int y = mY[pos];
      for (int v = 0; v < mOrder; ++v) {
        mTable[x][y] = v;
        int mask = flags;
        if (x < y) {
          mask &= v == mTable[y][x] ? ~ANTI_COMMUTATIVE : ~COMMUTATIVE;
        }
        if ((mask & (ASSOCIATIVE | ANTI_ASSOCIATIVE)) != 0) {
          mask = check(mask);
        }
        search(pos + 1, mask, pos < mOrder || stabilizer == 1 ? stabilizer : restrict(stabilizer, x, y, v), multiplicity);
      }
      mTable[x][y] = -1;
    }

    private Z[] row() {
      search(0, mRequired | mExcluded, mPermutations.size(), Z.ONE);
      // Each isomorphism class contributes its orbit size in labeled operations.
      for (int k = 0; k < mCounts.length; ++k) {
        mCounts[k] = mCounts[k].divide(mSizes[k]);
      }
      if (mOutput == Output.BY_SIZE) {
        return mCounts;
      }
      Z sum = Z.ZERO;
      for (int k = 0; k < mCounts.length; ++k) {
        sum = sum.add(mOutput == Output.LABELED ? mCounts[k].multiply(mSizes[k]) : mCounts[k]);
      }
      return new Z[] {sum};
    }
  }

  @Override
  public Z next() {
    if (mIndex == mRow.length) {
      mRow = new Search(mN++).row();
      mIndex = 0;
    }
    return mRow[mIndex++];
  }
}
