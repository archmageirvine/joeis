package irvine.oeis.a376;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A376505 Number of m &lt;= n such that rad(m) | n that are neither squarefree nor prime powers, where rad = A007947.
 * @author Gregory Morse
 */
public class A376505 extends LambdaSequence {

  private static long count(final Z[] primes, final int k, final long bound, final int used, final boolean repeated) {
    if (k == primes.length) {
      return used > 1 && repeated ? 1 : 0;
    }
    long sum = count(primes, k + 1, bound, used, repeated);
    final long p = primes[k].longValueExact();
    boolean higher = repeated;
    for (long b = bound / p; b > 0; b /= p) {
      sum += count(primes, k + 1, b, used + 1, higher);
      higher = true;
    }
    return sum;
  }

  private static Z count(final long n) {
    final Z[] primes = Jaguar.factor(n).toZArray();
    return primes.length < 2 ? Z.ZERO : Z.valueOf(count(primes, 0, n, 0, false));
  }

  /** Construct the sequence. */
  public A376505() {
    super(1, A376505::count);
  }
}
