package irvine.oeis.a392;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A392459 Numbers that cannot be expressed as the sum of the partial products of some sequence of primes.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A392459 extends FiniteSequence {

  /** Construct the sequence. */
  public A392459() {
    super(1, FINITE, new int[0]);
    final Fast prime = new Fast();
    final TreeSet<Long> terms = new TreeSet<>();
    final TreeSet<Long> candidates = new TreeSet<>();
    candidates.add(1L);
    while (!candidates.isEmpty()) {
      final long n = candidates.pollFirst();
      // Removing the first prime p leaves n/p - 1 to be represented.
      boolean valid = true;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        if (!terms.contains(n / p.longValue() - 1)) {
          valid = false;
          break;
        }
      }
      if (valid) {
        terms.add(n);
        add(Z.valueOf(n));
        // Every further obstruction is composite, with least prime p <= its cofactor.
        for (long p = 2; p <= n + 1; p = prime.nextPrime(p)) {
          candidates.add(p * (n + 1));
        }
      }
    }
  }
}
