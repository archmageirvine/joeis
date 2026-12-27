package irvine.oeis.a297;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A297960 a(1) = number of 1-digit primes (that is, 4: 2,3,5,7); then a(n) = number of distinct n-digit prime numbers obtained by alternately right- and left-concatenating a digit to the a(n-1) primes obtained in the previous iteration.
 * @author Georg Fischer, Gregory Morse
 */
public class A297960 extends FiniteSequence {

  A297960(final boolean startLeft) {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    List<Long> row = List.of(2L, 3L, 5L, 7L);
    boolean left = startLeft;
    long place = 10;
    while (!row.isEmpty()) {
      add(Z.valueOf(row.size()));
      final List<Long> next = new ArrayList<>();
      for (final long p : row) {
        for (int d = 1; d <= 9; ++d) {
          final long q = left ? d * place + p : 10 * p + d;
          if (prime.isPrime(q)) {
            next.add(q);
          }
        }
      }
      row = next;
      place *= 10;
      left = !left;
    }
  }

  /** Construct the sequence. */
  public A297960() {
    this(false);
  }
}
