package irvine.oeis.a244;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A244369 Palindromic right-angled primes.
 * @author Georg Fischer, Gregory Morse
 */
public class A244369 extends FiniteSequence {

  /**
   * Construct the sequence for a given base.
   * @param base base
   */
  protected A244369(final int base) {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    final TreeSet<Z> values = new TreeSet<>();
    for (int d = 1; d < base; ++d) {
      for (int step = -1; step <= 1; step += 2) {
        Z left = Z.valueOf(d);
        for (int k = d + step; k >= 0 && k < base; k += step) {
          left = left.multiply(base).add(k);
          Z n = left;
          for (int j = k; j != d; j -= step) {
            n = n.multiply(base).add(j - step);
          }
          if (prime.isPrime(n)) {
            values.add(n);
          }
        }
      }
    }
    for (final Z n : values) {
      add(n);
    }
  }

  /** Construct the sequence. */
  public A244369() {
    this(10);
  }
}
