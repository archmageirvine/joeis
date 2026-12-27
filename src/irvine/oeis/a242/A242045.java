package irvine.oeis.a242;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A242045 Numbers that can be written as a sum of prime numbers, where all of the digits from 1 to 5 appear exactly once in the primes.
 * @author Georg Fischer, Gregory Morse
 */
public class A242045 extends FiniteSequence {

  private static void search(final Fast prime, final TreeSet<Z> sums, final int used, final int sum, final int part) {
    if (used == 62 && part == 0) {
      sums.add(Z.valueOf(sum));
      return;
    }
    for (int d = 1; d <= 5; ++d) {
      final int mask = 1 << d;
      if ((used & mask) == 0) {
        final int next = 10 * part + d;
        search(prime, sums, used | mask, sum, next);
        if (prime.isPrime(next)) {
          search(prime, sums, used | mask, sum + next, 0);
        }
      }
    }
  }

  /** Construct the sequence. */
  public A242045() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> sums = new TreeSet<>();
    search(new Fast(), sums, 0, 0, 0);
    for (final Z sum : sums) {
      add(sum);
    }
  }
}
