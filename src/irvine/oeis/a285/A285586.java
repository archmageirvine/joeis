package irvine.oeis.a285;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A285586 Complete list of numbers n for which there exists no prime number between n and 9n/8 inclusive.
 * @author Georg Fischer, Gregory Morse
 */
public class A285586 extends FiniteSequence {

  /** Construct the sequence. */
  public A285586() {
    super(1, FINITE, new Z[0]);
    // Dusart's short interval bound implies a prime in (n,9n/8] for n >= 400000.
    final Fast prime = new Fast();
    long p = 2;
    for (int n = 1; n < 400000; ++n) {
      if (n > p) {
        p = prime.nextPrime(p);
      }
      if (8 * p > 9L * n) {
        add(Z.valueOf(n));
      }
    }
  }
}
