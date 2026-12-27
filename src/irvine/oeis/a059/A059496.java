package irvine.oeis.a059;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A059496 a(1) = 2; a(n+1) is obtained by and trying to change just one digit of a(n), starting with the least significant digit, until a new prime is reached. Take the lexicographically earliest sequence. Digits may be replaced by any nonzero digit.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A059496 extends FiniteSequence {

  private static int successor(final Fast prime, final Set<Integer> used, final int n) {
    for (int place = 1; ; place *= 10) {
      final int old = n / place % 10;
      for (int digit = 1; digit <= 9; ++digit) {
        final int candidate = n + (digit - old) * place;
        if (!used.contains(candidate) && prime.isPrime(candidate)) {
          return candidate;
        }
      }
      if (place > n) {
        return n;
      }
    }
  }

  /** Construct the sequence. */
  public A059496() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    final Set<Integer> used = new HashSet<>();
    int n = 2;
    while (used.add(n)) {
      add(Z.valueOf(n));
      n = successor(prime, used, n);
    }
  }
}
