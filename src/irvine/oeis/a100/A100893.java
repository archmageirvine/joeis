package irvine.oeis.a100;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A100893 a(n) = smallest n-digit prime formed by appending a digit to a(n-1); a(1) = 2.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A100893 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param offset first index
   * @param start starting value
   * @param largest choose the greatest instead of the least extension
   */
  protected A100893(final int offset, final long start, final boolean largest) {
    super(offset, FINITE, new Z[0]);
    final Fast primes = new Fast();
    long t = start;
    outer:
    while (true) {
      add(Z.valueOf(t));
      final long prefix = Math.multiplyExact(10L, t);
      for (int d = 0; d < 10; ++d) {
        final long p = Math.addExact(prefix, largest ? 9 - d : d);
        if (primes.isPrime(p)) {
          t = p;
          continue outer;
        }
      }
      break;
    }
  }

  /** Construct the sequence. */
  public A100893() {
    this(1, 2, false);
  }
}
