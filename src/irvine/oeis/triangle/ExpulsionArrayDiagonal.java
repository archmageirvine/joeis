package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Diagonals of Kimberling expulsion arrays with a fixed shuffle of the two halves.
 * @author Gregory Morse
 */
public class ExpulsionArrayDiagonal extends Sequence1 {

  private final boolean mLeftFirst;
  private final boolean mReverseLeft;
  private final boolean mReverseRight;
  private long mN = 0;

  /**
   * Construct the diagonal for the specified shuffle.
   * @param leftFirst take the first entry from the left half
   * @param reverseLeft traverse the left half in reverse
   * @param reverseRight traverse the right half in reverse
   */
  protected ExpulsionArrayDiagonal(final boolean leftFirst, final boolean reverseLeft, final boolean reverseRight) {
    mLeftFirst = leftFirst;
    mReverseLeft = reverseLeft;
    mReverseRight = reverseRight;
  }

  @Override
  public Z next() {
    long row = ++mN;
    long col = row;
    // Trace backwards through the riffles until the entry is in an appended tail.
    while (col < 2 * row - 3) {
      final long k = (col - 1) / 2;
      if (((col & 1) != 0) == mLeftFirst) {
        col = mReverseLeft ? row - 2 - k : 1 + k;
      } else {
        col = mReverseRight ? 2 * row - 3 - k : row + k;
      }
      --row;
    }
    return Z.valueOf(row + col - 1);
  }
}
