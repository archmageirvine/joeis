package irvine.oeis.a284;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A284788 Even numbers that cannot be represented in at least two ways as the sum of two odd composites.
 * @author Georg Fischer, Gregory Morse
 */
public class A284788 extends FiniteSequence {

  /** Construct the sequence. */
  public A284788() {
    super(1, FINITE, new Z[0]);
    // For even n >= 108, write n = (9 + 6k) + (15 + 10j). Choose
    // k in [0,4] modulo 5; k+5 and k+10 also work, giving >= 2 unordered pairs.
    final Fast prime = new Fast();
    for (int n = 2; n < 108; n += 2) {
      int count = 0;
      for (int k = 9; k <= n / 2 && count < 2; k += 2) {
        if (!prime.isPrime(k) && !prime.isPrime(n - k)) {
          ++count;
        }
      }
      if (count < 2) {
        add(Z.valueOf(n));
      }
    }
  }
}
