package irvine.oeis.a159;

import java.util.function.BiPredicate;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A159911 Prime times: primes of the form HMM with primes H, MM, 0&lt;H&lt;24, 0&lt;MM&lt;60.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A159911 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param limit exclusive upper bound
   * @param accept condition on the two primes
   */
  protected A159911(final int limit, final BiPredicate<Integer, Integer> accept) {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    for (long p = 2; p < limit; p = prime.nextPrime(p)) {
      final int h = (int) (p / 100);
      final int m = (int) (p % 100);
      if (prime.isPrime(h) && prime.isPrime(m) && accept.test(h, m)) {
        add(Z.valueOf(p));
      }
    }
  }

  /** Construct the sequence. */
  public A159911() {
    this(2400, (h, m) -> m < 60);
  }
}
