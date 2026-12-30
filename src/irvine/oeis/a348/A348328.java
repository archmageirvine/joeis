package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.array.DynamicLongArray;

/**
 * A348328 Records inventory sequence: Record the number of record terms seen thus far, then the number of zero terms, then number of 1's, then 2's, etc until recording another zero term, at which point the count is repeated, as above.
 * @author Gregory Morse
 */
public class A348328 extends Sequence0 {

  private final DynamicLongArray mCounts = new DynamicLongArray();
  private long mMax = -1;
  private long mRecords = 0;
  private int mK = -1;

  @Override
  public Z next() {
    final long t = mK < 0 ? mRecords : mCounts.get(mK);
    if (t > mMax) {
      mMax = t;
      ++mRecords;
    }
    mCounts.increment(Math.toIntExact(t));
    mK = t == 0 ? -1 : mK + 1;
    return Z.valueOf(t);
  }
}
