package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicLongArray;

/**
 * A403139 a(n) is the least starting index i &gt;= 1 of a block of k = A403235(n) consecutive Fibonacci numbers F_i, F_(i+1), ..., F_(i+k-1) whose sum of squares is divisible by k.
 * @author Sean A. Irvine
 */
public class A403139 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      if (++mN == 1) {
        return Z.ONE;
      }
      final long p = A403235.pisano(mN);
      final LongDynamicLongArray f = new LongDynamicLongArray();
      f.set(2, 1 % mN);
      for (long j = 3; j <= p + mN + 1; ++j) {
        f.set(j, (f.get(j - 1) + f.get(j - 2)) % mN);
      }
      for (int i = 1; i <= p; ++i) {
        if ((f.get(i + mN) * f.get(i + mN + 1) - f.get(i) * f.get(i + 1)) % mN == 0) {
          return Z.valueOf(i);
        }
      }
    }
  }
}
