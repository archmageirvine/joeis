package irvine.oeis.a272;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A272552 Numbers n such that n*prime(n) is a pandigital number containing digits 0-9 exactly once.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A272552 extends FiniteSequence {

  /** Construct the sequence. */
  public A272552() {
    super(1, FINITE, new Z[0]);
    final Fast primes = new Fast();
    long p = 1;
    for (long n = 1; ; ++n) {
      p = primes.nextPrime(p);
      final long v = n * p;
      if (v >= 10000000000L) {
        break;
      }
      if (Functions.SYNDROME.i(v) == 1023) {
        add(Z.valueOf(n));
      }
    }
  }
}
