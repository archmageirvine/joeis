package irvine.oeis.a100;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicBooleanArray;

/**
 * A100435 Number of distinct products i*j*k for 1 &lt;= i &lt;= j &lt; k &lt;= n.
 * @author Gregory Morse
 */
public class A100435 extends Sequence1 {

  private final LongDynamicBooleanArray mSeen = new LongDynamicBooleanArray();
  private long mCount = 0;
  private long mN = 0;

  protected void add(final long value) {
    if (!mSeen.isSet(value)) {
      mSeen.set(value);
      ++mCount;
    }
  }

  protected void update(final long n) {
    for (long j = 1; j < n; ++j) {
      for (long i = 1; i <= j; ++i) {
        add(i * j * n);
      }
    }
  }

  @Override
  public Z next() {
    update(++mN);
    return Z.valueOf(mCount);
  }
}
