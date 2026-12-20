package irvine.oeis.a338;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A338779 a(n) is the smallest number k such that period of continued fraction for sqrt(prime(j)) equal for all prime(k) &lt;= prime(j) &lt; prime(k + n).
 * @author Georg Fischer
 */
public class A338779 extends LambdaSequence {

  private static long period(final long p) {
    final long root = Functions.SQRT.l(p);
    long m = 0;
    long d = 1;
    long a = root;
    long len = 0;
    do {
      m = d * a - m;
      d = (p - m * m) / d;
      a = (root + m) / d;
      ++len;
    } while (a != 2 * root);
    return len;
  }

  /** Construct the sequence. */
  public A338779() {
    super(1, n -> {
      final Fast primes = new Fast();
      long index = 0;
      long run = 0;
      long prev = 0;
      for (long p = 2; ; p = primes.nextPrime(p)) {
        ++index;
        final long len = period(p);
        run = len == prev ? run + 1 : 1;
        if (run == n) {
          return Z.valueOf(index - n + 1);
        }
        prev = len;
      }
    });
  }
}
