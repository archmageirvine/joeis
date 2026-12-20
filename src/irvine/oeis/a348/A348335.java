package irvine.oeis.a348;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A348335 a(n) = smallest k such that the sum of the divisors of the n numbers from k to k+n-1 equals sigma(k+n), or -1 if no such k exists.
 * @author Georg Fischer
 */
public class A348335 extends LambdaSequence {

  /** Construct the sequence. */
  public A348335() {
    super(1, n -> {
      final long[] window = new long[Math.toIntExact(n)];
      long sum = 0;
      for (long k = 1; ; ++k) {
        final long s = Functions.SIGMA.z(k).longValueExact();
        if (k > n && sum == s) {
          return Z.valueOf(k - n);
        }
        final int j = (int) ((k - 1) % n);
        sum = Math.addExact(sum - window[j], s);
        window[j] = s;
      }
    });
  }
}
