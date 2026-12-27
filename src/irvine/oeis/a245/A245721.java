package irvine.oeis.a245;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A245721 The set of 16 consecutive primes forming a 4 X 4 pandiagonal magic square with the smallest magic constant, 682775764735680 = A256234(1).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A245721 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param n order of the square
   * @param magic magic constant
   */
  protected A245721(final int n, final long magic) {
    super(1, FINITE, new Z[0]);
    // The given row sum fixes the total and hence the block uniquely.
    final Fast primes = new Fast();
    long p = magic / n;
    for (int k = 0; k < n * n; ++k) {
      p = primes.prevPrime(p);
    }
    long q = p;
    long sum = 0;
    for (int k = 0; k < n * n; ++k) {
      sum += q;
      q = primes.nextPrime(q);
    }
    while (sum < n * magic) {
      sum += q - p;
      p = primes.nextPrime(p);
      q = primes.nextPrime(q);
    }
    for (int k = 0; k < n * n; ++k) {
      add(Z.valueOf(p));
      p = primes.nextPrime(p);
    }
  }

  /** Construct the sequence. */
  public A245721() {
    this(4, 682775764735680L);
  }
}
