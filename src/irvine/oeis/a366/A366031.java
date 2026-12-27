package irvine.oeis.a366;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A366031 Square array A(n, k), n, k &gt;= 0, read and filled by upwards antidiagonals the greedy way with distinct nonnegative integers such that the binary expansions of any two distinct terms in the same row or column or antidiagonal have no common 1's.
 * @author Gregory Morse
 */
public class A366031 extends Sequence0 {

  private final List<Z> mRows = new ArrayList<>();
  private final List<Z> mCols = new ArrayList<>();
  private final Set<Z> mUsed = new HashSet<>();
  private final boolean mCheckDiagonal;
  private Z mDiagonal = Z.ZERO;
  private int mRow = -1;

  protected A366031(final boolean checkDiagonal) {
    mCheckDiagonal = checkDiagonal;
  }

  @Override
  public Z next() {
    if (++mRow == mRows.size()) {
      mRows.add(Z.ZERO);
      mCols.add(Z.ZERO);
      mRow = 0;
      mDiagonal = Z.ZERO;
    }
    final int col = mCols.size() - 1 - mRow;
    final Z mask = mRows.get(mRow).or(mCols.get(col)).or(mDiagonal);
    Z v = Z.ZERO;
    while (!mUsed.add(v)) {
      // Carry past every bit forbidden in this cell.
      v = v.or(mask).add(1).andNot(mask);
    }
    mRows.set(mRow, mRows.get(mRow).or(v));
    mCols.set(col, mCols.get(col).or(v));
    if (mCheckDiagonal) {
      mDiagonal = mDiagonal.or(v);
    }
    return v;
  }

  /** Construct the sequence. */
  public A366031() {
    this(true);
  }
}
