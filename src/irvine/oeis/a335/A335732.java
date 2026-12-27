package irvine.oeis.a335;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A335732 Emirps whose concatenation of adjacent digit differences either form an emirp that also has this characteristic or form a single-digit prime, and whose emirp also has this characteristic.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A335732 extends FiniteSequence {

  /** Construct the sequence. */
  public A335732() {
    super(1, FINITE, new int[0]);
    // Invert the difference operation, starting with single-digit primes.
    final TreeSet<Long> terms = new TreeSet<>();
    final Fast prime = new Fast();
    for (long p = 2; p < 10; p = prime.nextPrime(p)) {
      extend(terms, p);
    }
    for (final long n : terms) {
      add(Z.valueOf(n));
    }
  }

  private static void extend(final TreeSet<Long> terms, final long n) {
    for (int first = 1; first < 10; ++first) {
      build(terms, Long.toString(n), 0, first);
    }
  }

  private static void build(final TreeSet<Long> terms, final String digits, final int k, final long n) {
    if (k == digits.length()) {
      if (Predicates.EMIRP.is(n) && terms.add(n)) {
        extend(terms, n);
      }
    } else {
      final int d = digits.charAt(k) - '0';
      final long last = n % 10;
      if (last >= d) {
        build(terms, digits, k + 1, n * 10 + last - d);
      }
      if (d != 0 && last + d < 10) {
        build(terms, digits, k + 1, n * 10 + last + d);
      }
    }
  }
}
