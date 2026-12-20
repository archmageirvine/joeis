package irvine.oeis.a003;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicByteArray;
import irvine.util.array.LongDynamicLongArray;

/**
 * A003044 For n &gt; 4, a(n) is the least integer &gt; a(n-1) with precisely two representations a(n) = a(i) + a(j), 1 &lt;= i &lt; j &lt; n; and a(n) = n for n=1..4.
 * @author Sean A. Irvine
 */
public class A003044 extends Sequence1 {

  private final LongDynamicByteArray mReps = new LongDynamicByteArray();
  private final LongDynamicLongArray mTerms = new LongDynamicLongArray();
  private long mLast = 0;

  protected int numReps() {
    return 2;
  }

  @Override
  public Z next() {
    ++mLast;
    if (mTerms.length() >= 2L * numReps()) {
      while (mReps.get(mLast) != numReps()) {
        ++mLast;
      }
    }
    for (long k = 0; k < mTerms.length(); ++k) {
      final long t = Math.addExact(mTerms.get(k), mLast);
      final byte v = mReps.get(t);
      if (v <= numReps()) {
        mReps.set(t, (byte) (v + 1));
      }
    }
    mTerms.set(mTerms.length(), mLast);
    return Z.valueOf(mLast);
  }
}
