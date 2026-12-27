package irvine.oeis.a226;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A226949 Number of twin prime pairs of the form k*n +/- 1 with k &lt;= n.
 * @author Gregory Morse
 */
public class A226949 extends LambdaSequence {

  /** Construct the sequence. */
  public A226949() {
    this(new Fast());
  }

  private A226949(final Fast prime) {
    super(1, n -> {
      long count = 0;
      final long step = (n & 1) == 0 ? 1 : 2;
      for (long k = step; k <= n; k += step) {
        final long center = Math.multiplyExact(k, n);
        if (prime.isPrime(center - 1) && prime.isPrime(center + 1)) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
