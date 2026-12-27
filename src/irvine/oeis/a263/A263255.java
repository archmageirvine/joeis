package irvine.oeis.a263;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A263255 Square array A(r,c), where each row r lists all numbers that are r edges distant from the infinite trunk (A259934) of the tree defined by edge-relation A049820(child) = parent.
 * @author Gregory Morse
 */
public class A263255 extends Sequence0 {

  private final List<List<Integer>> mRows = new ArrayList<>();
  private final A263254 mDistance = new A263254();
  private final boolean mTranspose;
  private int mN;
  private int mDiagonal = -1;
  private int mRow;

  protected A263255(final boolean transpose) {
    mTranspose = transpose;
  }

  /** Construct the sequence. */
  public A263255() {
    this(false);
  }

  @Override
  public Z next() {
    if (mRow > mDiagonal) {
      ++mDiagonal;
      mRow = 0;
    }
    final int r = mTranspose ? mDiagonal - mRow : mRow;
    final int c = mDiagonal - r;
    ++mRow;
    while (r >= mRows.size() || c >= mRows.get(r).size()) {
      final int d = mDistance.next().intValueExact();
      while (mRows.size() <= d) {
        mRows.add(new ArrayList<>());
      }
      mRows.get(d).add(mN++);
    }
    return Z.valueOf(mRows.get(r).get(c));
  }
}
