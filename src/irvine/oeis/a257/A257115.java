package irvine.oeis.a257;

import irvine.factor.prime.Fast;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A257115 Smallest k such that none of k + 1, k + 3,... k + 2n - 1 are squarefree and all of k + 2, k + 4,... k + 2n are squarefree.
 * @author Georg Fischer, Gregory Morse
 */
public class A257115 extends FiniteSequence {

  A257115(final int offset, final boolean primesOnly) {
    super(offset, FINITE, new Z[0]);
    final Fast prime = new Fast();
    // Among nine consecutive even increments one gives a multiple of 9.
    // For a prime starting point the first eight already suffice.
    final int max = primesOnly ? 7 : 8;
    for (long k = primesOnly ? 2 : 1; size() + offset <= max; k = primesOnly ? prime.nextPrime(k) : k + 1) {
      int n = 0;
      while (!Predicates.SQUARE_FREE.is(k + 2 * n + 1) && Predicates.SQUARE_FREE.is(k + 2 * n + 2)) {
        ++n;
      }
      while (size() + offset <= n) {
        add(Z.valueOf(k));
      }
    }
  }

  /** Construct the sequence. */
  public A257115() {
    this(0, false);
  }
}
