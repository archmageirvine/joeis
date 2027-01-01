package irvine.oeis.a123;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A123341 a(1) = 1, a(n) = Sum_{k=1..pi(n)} a(n-k) for n &gt; 1, where pi(n) is the number of primes less than or equal to n.
 * @author Gregory Morse
 */
public class A123341 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A123341() {
    super(1, new long[] {1}, (n, a) -> {
      final long limit = Functions.PRIME_PI.l(n);
      Z sum = Z.ZERO;
      for (long k = 1; k <= limit; ++k) {
        sum = sum.add(a.apply(n - k));
      }
      return sum;
    });
  }
}
