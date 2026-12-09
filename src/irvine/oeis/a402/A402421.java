package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A400000 The city-building sequence: a(n) = the height h of the shortest building which can see exactly h earlier buildings.
 * @author Sean A. Irvine
 */
public class A402421 extends CachedSequence {

  /** Construct the sequence. */
  public A402421() {
    super(1, Long.class, (self, n) -> {
      if (n == 1) {
        return Z.ONE;
      }
      long k = 0;
      while (true) {
        ++k;
        long cnt = 0;
        long mnum = -n;
        long mden = 1;
        for (long j = n - 1; j > 0; --j) {
          final long jmnum = self.a(j).longValueExact() - k;
          final long jmden = n - j;
          if (jmnum * mden >= mnum * jmden) {
            mnum = jmnum;
            mden = jmden;
            if (++cnt > k) {
              break;
            }
          }
        }
        if (cnt == k - 1) {
          return Z.valueOf(k);
        }
      }
    });
  }
}
