package irvine.oeis.a213;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A213356 Numbers that are not the sum of distinct primes with prime subscripts.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A213356 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param primes restrict to prime exceptions
   */
  protected A213356(final boolean primes) {
    super(1, FINITE, new Z[0]);
    // Dressler and Parker proved that every integer above 96 is represented.
    final Fast prime = new Fast();
    Z sums = Z.ONE;
    for (long p = 2; ; p = prime.nextPrime(p)) {
      final int q = Functions.PRIME.i(p);
      if (q > 96) {
        break;
      }
      sums = sums.or(sums.shiftLeft(q));
    }
    for (int k = 1; k <= 96; ++k) {
      if (!sums.testBit(k) && (!primes || prime.isPrime(k))) {
        add(Z.valueOf(k));
      }
    }
  }

  /** Construct the sequence. */
  public A213356() {
    this(false);
  }
}
