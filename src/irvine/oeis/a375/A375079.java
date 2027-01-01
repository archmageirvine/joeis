package irvine.oeis.a375;

import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A375079 a(n) = a(n-1) + a(n-2) + ... + a(n-k) where k = (a(n-1) mod (n-1)) + 1 for n &gt;= 3, with a(1) = 1 and a(2) = 2.
 * @author Gregory Morse
 */
public class A375079 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A375079() {
    super(1, new long[] {1, 2}, (n, a) -> {
      final long limit = a.apply(n - 1).mod(n - 1) + 1;
      Z sum = Z.ZERO;
      for (long k = 1; k <= limit; ++k) {
        sum = sum.add(a.apply(n - k));
      }
      return sum;
    });
  }
}
