package irvine.oeis.gf;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Numerators of successive derivatives of the generating function for Fibonacci numbers or their squares.
 * @author Gregory Morse
 */
public class FibonacciDerivativeSequence extends Sequence0 {

  private final int[] mDen;
  private final boolean mSquares;
  private final boolean mReverse;
  private Z[] mRow;
  private int mOrder = 0;
  private int mPos = 0;

  /**
   * Construct the sequence.
   * @param squares use squares of Fibonacci numbers
   * @param reverse start each row with the highest power
   */
  protected FibonacciDerivativeSequence(final boolean squares, final boolean reverse) {
    mSquares = squares;
    mReverse = reverse;
    mDen = squares ? new int[] {1, -2, -2, 1} : new int[] {1, -1, -1};
    mRow = squares ? new Z[] {Z.ZERO, Z.ONE, Z.NEG_ONE} : new Z[] {Z.ZERO, Z.ONE};
  }

  private void advance() {
    // Differentiating P/D^r gives (D P' - r D' P)/D^(r+1).
    ++mOrder;
    final Z[] row = new Z[mRow.length + mDen.length - 2];
    Arrays.fill(row, Z.ZERO);
    for (int i = 0; i < mRow.length; ++i) {
      for (int j = i == 0 ? 1 : 0; j < mDen.length; ++j) {
        final int k = i + j - 1;
        row[k] = row[k].add(mRow[i].multiply((i - (long) mOrder * j) * mDen[j]));
      }
    }
    mRow = row;
    mPos = 0;
  }

  @Override
  public Z next() {
    if (mPos == mRow.length) {
      advance();
    }
    final Z t = mRow[mReverse ? mRow.length - 1 - mPos : mPos];
    ++mPos;
    // For positive derivatives A079461 uses the denominator (x^2 + x - 1)^(r+1).
    return !mSquares && mOrder > 0 && (mOrder & 1) == 0 ? t.negate() : t;
  }
}
