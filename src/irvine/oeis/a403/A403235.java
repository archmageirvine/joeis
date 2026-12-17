package irvine.oeis.a403;

import irvine.oeis.FilterNumberSequence;
import irvine.util.array.LongDynamicLongArray;

/**
 * A403235 Numbers k &gt;= 1 such that (F_(i+k-1)*F_(i+k) - F_(i-1)*F_i)/k is an integer for some i in [1..A001175(k)], where F_j = A000045(j).
 * @author Sean A. Irvine
 */
public class A403235 extends FilterNumberSequence {

  static long pisano(final long k) {
    long a = 0;
    long b = 1;
    long n = 0;
    while (true) {
      final long c = (a + b) % k;
      a = b;
      b = c;
      ++n;
      if (a == 0 && b == 1) {
        return n;
      }
    }
  }

  /** Construct the sequence. */
  public A403235() {
    super(1, k -> {
      if (k == 1) {
        return true;
      }
      final long p = pisano(k);
      final LongDynamicLongArray f = new LongDynamicLongArray();
      f.set(2, 1 % k);
      for (long j = 3; j <= p + k + 1; ++j) {
        f.set(j, (f.get(j - 1) + f.get(j - 2)) % k);
      }
      for (int i = 1; i <= p; ++i) {
        if ((f.get(i + k) * f.get(i + k + 1) - f.get(i) * f.get(i + 1)) % k == 0) {
          return true;
        }
      }
      return false;
    });
  }
}
