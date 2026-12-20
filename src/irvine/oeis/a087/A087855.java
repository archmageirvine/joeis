package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a086.A086567;
import irvine.util.array.LongDynamicLongArray;

/**
 * A087855 a(n) = number of values k such that A086567(k) = n.
 * @author Sean A. Irvine
 */
public class A087855 extends Sequence1 {

  private final LongDynamicLongArray mCounts = new LongDynamicLongArray();
  private final Sequence mA = new A086567();
  private long mN = 0;
  private long mM = 0;

  @Override
  public Z next() {
    ++mN;
    while (mM <= mN * mN) {
      ++mM;
      final long v = mA.next().longValueExact();
      if (v != 0) {
        if (v < mN) {
          throw new RuntimeException("Heuristic failed: count for " + v + " should have been higher");
        }
        mCounts.increment(v);
      }
    }
    return Z.valueOf(mCounts.get(mN));
  }
}
