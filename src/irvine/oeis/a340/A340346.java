package irvine.oeis.a340;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A340346 The largest divisor of n that is a term of A055932 (numbers divisible by all primes smaller than their largest prime factor).
 * @author Gregory Morse
 */
public class A340346 extends LambdaSequence {

  /** Construct the sequence. */
  public A340346() {
    super(1, n -> {
      long k = n;
      long p = 2;
      while (k % p == 0) {
        do {
          k /= p;
        } while (k % p == 0);
        p = Functions.NEXT_PRIME.l(p);
      }
      return Z.valueOf(n / k);
    });
  }
}
