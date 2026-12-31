package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A088043 Number of partitions of n into parts which can be arranged to form a geometric progression (possibly with a common ratio of 1). (For every partition there exists a geometric progression in which this partition fits in as successive terms.).
 * @author Sean A. Irvine
 */
public class A088043 extends Sequence1 {

  private long mN = 0;
  private long mCount = 0;

  private void search(final long start) {
    if (start == mN) {
      ++mCount;
      return;
    }
    for (long r = 1; r < mN; ++r) {
      long s = start;
      long k = s;
      while (s < mN) {
        k *= r;
        s += k;
      }
      if (s == mN) {
        ++mCount;
      }
    }
  }

  @Override
  public Z next() {
    ++mN;
    mCount = 0;
    for (long s = 1; s <= mN; ++s) {
      search(s);
    }
    return Z.valueOf(mCount);
  }
}
