package irvine.oeis.a167;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A167050 Squarefree numbers with as many decimal digits as distinct prime factors.
 * @author Gregory Morse
 */
public class A167050 extends FiniteSequence {

  private static void search(final Fast primes, final TreeSet<Long> row, final long limit, final int left, final long product, final long previous) {
    if (left == 0) {
      if (product >= limit / 10) {
        row.add(product);
      }
      return;
    }
    for (long p = primes.nextPrime(previous); ; p = primes.nextPrime(p)) {
      // Each remaining prime is at least p.
      long bound = (limit - 1) / product;
      for (int k = 0; k < left; ++k) {
        bound /= p;
      }
      if (bound == 0) {
        return;
      }
      search(primes, row, limit, left - 1, product * p, p);
    }
  }

  /**
   * Construct the sequence.
   * @param select negative for minima, positive for maxima, zero for all
   */
  protected A167050(final int select) {
    super(1, FINITE, new int[0]);
    final Fast primes = new Fast();
    long limit = 1;
    // The eleventh primorial exceeds 10^11, and every later prime exceeds 10.
    for (int n = 1; n <= 10; ++n) {
      limit *= 10;
      final TreeSet<Long> row = new TreeSet<>();
      search(primes, row, limit, n, 1, 1);
      if (select == 0) {
        for (final long k : row) {
          add(Z.valueOf(k));
        }
      } else {
        add(Z.valueOf(select < 0 ? row.first() : row.last()));
      }
    }
  }

  /** Construct the sequence. */
  public A167050() {
    this(0);
  }
}
