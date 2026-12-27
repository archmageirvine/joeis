package irvine.oeis.a304;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A304244 Numbers that yield a prime when prime(k) is inserted after the k-th digit, for any k &gt;= 1, k &lt; number of digits.
 * @author Georg Fischer, Gregory Morse
 */
public class A304244 extends FiniteSequence {

  /** Construct the sequence. */
  public A304244() {
    super(1, FINITE, new Z[0]);
    // Inserting 2, 3 and 7 covers all residues modulo 3, so at most four digits.
    final Fast prime = new Fast();
    for (int n = 0; n < 10000; ++n) {
      int place = 1;
      while (10 * place <= n) {
        place *= 10;
      }
      long p = 2;
      while (place > 1 && prime.isPrime((10L * (n / place) + p) * place + n % place)) {
        place /= 10;
        p = prime.nextPrime(p);
      }
      if (place == 1) {
        add(Z.valueOf(n));
      }
    }
  }
}
