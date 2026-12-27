package irvine.oeis.a109;

import java.util.stream.IntStream;

import irvine.math.predicate.Predicates;
import irvine.oeis.FiniteSequence;

/**
 * A109075 Number of primes which use each of 0-to-n decimal digits exactly once.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A109075 extends FiniteSequence {

  private static int count(final int n, final int digits) {
    if (digits == 0) {
      return Predicates.PRIME.is(n) ? 1 : 0;
    }
    int total = 0;
    for (int d = n == 0 ? 1 : 0; (1 << d) <= digits; ++d) {
      if ((digits & (1 << d)) != 0) {
        total += count(10 * n + d, digits ^ (1 << d));
      }
    }
    return total;
  }

  /** Construct the sequence. */
  public A109075() {
    super(0, FINITE, IntStream.rangeClosed(0, 9).map(n -> n * (n + 1) % 3 == 0 ? 0 : count(0, (2 << n) - 1)).toArray());
  }
}
