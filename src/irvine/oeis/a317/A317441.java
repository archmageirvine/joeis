package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A317441 a(n) = number of k with 1 &lt;= k &lt;= n-1 such that a(k) and a(n-k) have the same binary length (A070939).
 * @author Gregory Morse
 */
public class A317441 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A317441() {
    super(1, new long[] {0}, (n, a) -> {
      long count = 0;
      for (long k = 1; 2 * k <= n; ++k) {
        final Z x = a.apply(k);
        final Z y = a.apply(n - k);
        if (Math.max(1, x.bitLength()) == Math.max(1, y.bitLength())) {
          count += 2 * k == n ? 1 : 2;
        }
      }
      return Z.valueOf(count);
    });
  }
}
