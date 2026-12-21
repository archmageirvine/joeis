package irvine.oeis.a091;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A091728 Number of prime ideals of Z[sqrt(-5)] of norm n.
 * @author Gregory Morse
 */
public class A091728 extends LambdaSequence {

  private static boolean splits(final long p) {
    final long r = p % 20;
    return r == 1 || r == 3 || r == 7 || r == 9;
  }

  /** Construct the sequence. */
  public A091728() {
    this(new Fast());
  }

  private A091728(final Fast prime) {
    super(1, n -> {
      if (n == 2 || n == 5) {
        return Z.ONE;
      }
      if (prime.isPrime(n)) {
        return splits(n) ? Z.TWO : Z.ZERO;
      }
      final long p = Functions.SQRT.l(n);
      return p * p == n && p != 2 && p != 5 && prime.isPrime(p) && !splits(p) ? Z.ONE : Z.ZERO;
    });
  }
}
