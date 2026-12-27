package irvine.oeis.a257;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A257937 Primes p such that one digit appears exactly six times together with a single different digit.
 * @author Georg Fischer, Gregory Morse
 */
public class A257937 extends FiniteSequence {

  /** Construct the sequence. */
  public A257937() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    final TreeSet<Integer> values = new TreeSet<>();
    for (int d = 0; d <= 9; ++d) {
      for (int e = 0; e <= 9; ++e) {
        if (d != e) {
          for (int m = 1; m <= 1000000; m *= 10) {
            final int p = 1111111 * d + (e - d) * m;
            if (p >= 1000000 && prime.isPrime(p)) {
              values.add(p);
            }
          }
        }
      }
    }
    for (final int p : values) {
      add(Z.valueOf(p));
    }
  }
}
