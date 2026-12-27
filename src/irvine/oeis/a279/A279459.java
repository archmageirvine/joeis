package irvine.oeis.a279;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A279459 Numbers n such that sum of the proper divisors of n is the square of the sum of the digits of n.
 * @author Georg Fischer, Gregory Morse
 */
public class A279459 extends FiniteSequence {

  /** Construct the sequence. */
  public A279459() {
    super(1, FINITE, new Z[0]);
    // Write n = pq with p the least prime factor. Then sqrt(n) <= q <= s^2,
    // where s is the digit sum. Hence n has at most 8 digits, as (9d)^4 < 10^(d-1) for d >= 9.
    final Fast prime = new Fast();
    final TreeSet<Integer> values = new TreeSet<>();
    for (int q = 2; q <= 72 * 72; ++q) {
      final int least = Functions.LPF.i(q);
      final int sigma = Functions.SIGMA1.i(q);
      for (int p = 2; p <= least; p = (int) prime.nextPrime(p)) {
        final int n = p * q;
        final int sum = p == least ? Functions.SIGMA1.i(n) - n : sigma + p * (sigma - q);
        final int s = Functions.DIGIT_SUM.i(n);
        if (sum == s * s) {
          values.add(n);
        }
      }
    }
    for (final int n : values) {
      add(Z.valueOf(n));
    }
  }
}
