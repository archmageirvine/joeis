package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.array.DynamicLongArray;

/**
 * A347738 A variant of the inventory sequence: record the number of terms &gt;= 0 thus far in the sequence, then the number of terms &gt;= 1 thus far, then the number of terms &gt;= 2 thus far, and so on, until a zero is recorded; the inventory then starts again, recording the number of terms &gt;= 0, etc.
 * @author Gregory Morse
 */
public class A347738 extends Sequence0 {

  private final DynamicLongArray mCounts = new DynamicLongArray();
  private long mTotal = 0;
  private long mBelow = 0;
  private int mK = 0;

  @Override
  public Z next() {
    final long t = mTotal - mBelow;
    mCounts.increment(Math.toIntExact(t));
    ++mTotal;
    if (t == 0) {
      mBelow = 0;
      mK = 0;
    } else {
      mBelow += mCounts.get(mK) + (t < mK ? 1 : 0);
      ++mK;
    }
    return Z.valueOf(t);
  }
}
