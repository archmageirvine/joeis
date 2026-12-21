package irvine.oeis.a141;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * A141727 Triangle T(n,k) read by rows. Entries are 0 and 1. Start with 1 in the top row, add a second row of 2n-1 elements (with n=2 -&gt; 3). Moving from left to right add 0 if the number of adjacent 1's is even or add 1 if it is odd.
 * @author Gregory Morse
 */
public class A141727 extends AbstractSequence {

  private final Sequence mRows;
  private final boolean mAlternate;
  private boolean mReverse;
  private int mWidth = -1;
  private int mRemaining;
  private Z mRow;

  protected A141727(final int offset, final Sequence rows, final boolean alternate, final boolean reverse) {
    super(offset);
    mRows = rows;
    mAlternate = alternate;
    mReverse = reverse;
  }

  /** Construct the sequence. */
  public A141727() {
    this(0, new A141733(), false, false);
  }

  @Override
  public Z next() {
    if (mRemaining == 0) {
      mWidth += 2;
      mRow = mRows.next();
      mRemaining = mWidth;
      if (mAlternate) {
        mReverse = !mReverse;
      }
    }
    --mRemaining;
    return mRow.testBit(mReverse ? mWidth - 1 - mRemaining : mRemaining) ? Z.ONE : Z.ZERO;
  }
}
