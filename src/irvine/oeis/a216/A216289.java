package irvine.oeis.a216;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A216289 Smallest k in which there are exactly n primes between 10*k and 10*k+9.
 * @author Georg Fischer, Gregory Morse
 */
public class A216289 extends FiniteSequence {

  /** Construct the sequence. */
  public A216289() {
    super(0, FINITE, new Z[0]);
    final Fast prime = new Fast();
    final Z[] first = new Z[5];
    int remaining = first.length;
    for (int k = 0; remaining > 0; ++k) {
      int count = 0;
      for (int j = 0; j < 10; ++j) {
        if (prime.isPrime(10L * k + j)) {
          ++count;
        }
      }
      if (first[count] == null) {
        first[count] = Z.valueOf(k);
        --remaining;
      }
    }
    for (final Z n : first) {
      add(n);
    }
  }
}
