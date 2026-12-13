package irvine.oeis.a286;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A286470 a(n) = maximal gap between indices of successive primes in the prime factorization of n.
 * @author Gregory Morse
 */
public class A286470 extends LambdaSequence {

  private static Z maxGap(final long n) {
    long prev = 0;
    long max = 0;
    for (final Z p : Jaguar.factor(n).toZArray()) {
      final long index = Functions.PRIME_PI.l(p);
      if (prev != 0) {
        max = Math.max(max, index - prev);
      }
      prev = index;
    }
    return Z.valueOf(max);
  }

  /** Construct the sequence. */
  public A286470() {
    super(1, A286470::maxGap);
  }
}
