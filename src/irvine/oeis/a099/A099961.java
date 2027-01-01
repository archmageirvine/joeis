package irvine.oeis.a099;

import java.util.function.IntPredicate;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A099961 Triangle read by rows: Each row is constructed by forming the partial sums of the previous row, reading from the right and at every third row repeating the final term.
 * @author Gregory Morse
 */
public class A099961 extends AbstractSequence {

  private final IntPredicate mRepeat;
  private final int mColumn;
  private Z[] mRow = {Z.ONE};
  private int mN;
  private int mK;

  protected A099961(final int offset, final IntPredicate repeat, final int column) {
    super(offset);
    mRepeat = repeat;
    mColumn = column;
  }

  protected A099961(final int column) {
    this(0, n -> n % 3 == 2, column);
  }

  /** Construct the sequence. */
  public A099961() {
    this(-1);
  }

  private void advance() {
    final int len = mRow.length;
    final Z[] next = new Z[mRepeat.test(++mN) ? len + 1 : len];
    Z sum = Z.ZERO;
    for (int k = 0; k < len; ++k) {
      sum = sum.add(mRow[len - 1 - k]);
      next[k] = sum;
    }
    if (next.length > len) {
      next[len] = sum;
    }
    mRow = next;
    mK = 0;
  }

  @Override
  public Z next() {
    while (mK == mRow.length || mColumn >= mRow.length) {
      advance();
    }
    if (mColumn < 0) {
      return mRow[mK++];
    }
    mK = mRow.length;
    return mRow[mColumn];
  }
}
