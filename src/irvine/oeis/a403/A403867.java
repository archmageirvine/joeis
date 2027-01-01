package irvine.oeis.a403;

import java.util.HashSet;
import java.util.LinkedList;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicLongArray;

/**
 * A403867 Starting with 1, repeatedly insert, from left to right, the least unused positive integer between each pair of adjacent terms and after the last term, such that it is coprime to and differs by more than 1 from each neighbor. The sequence lists the numbers in their order of introduction.
 * @author Sean A. Irvine
 */
public class A403867 extends Sequence1 {

  private final LinkedList<Long> mPending = new LinkedList<>();
  private final HashSet<Long> mUsed = new HashSet<>();
  private LongDynamicLongArray mA = new LongDynamicLongArray();
  private long mLeastUnused = 1;

  @Override
  public Z next() {
    if (mPending.isEmpty()) {
      if (mLeastUnused == 1) {
        mA.set(0, 1L);
        ++mLeastUnused;
        mPending.add(1L);
      } else {
        final LongDynamicLongArray next = new LongDynamicLongArray();
        while (mUsed.remove(mLeastUnused)) {
          ++mLeastUnused;
        }
        final long end = mA.length();
        for (long k = 1; k <= end; ++k) {
          final long t0 = mA.get(k - 1);
          final long t1 = mA.get(k);
          long j = mLeastUnused - 1;
          while (true) {
            while (mUsed.contains(++j)) {
              // do nothing
            }
            if (Math.abs(t0 - j) > 1 && Math.abs(t1 - j) > 1 && Functions.GCD.l(t0, j) == 1 && (t1 == 0 || Functions.GCD.l(t1, j) == 1)) {
              next.set(next.length(), t0);
              next.set(next.length(), j);
              mUsed.add(j);
              mPending.add(j);
              break;
            }
          }
        }
        mA = next;
      }
    }
    return Z.valueOf(mPending.pollFirst());
  }
}
