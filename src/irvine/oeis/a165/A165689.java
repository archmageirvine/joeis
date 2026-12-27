package irvine.oeis.a165;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A165689 Numbers n such that pi(n) = (1/10)*n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A165689 extends FiniteSequence {

  /** Construct the sequence. */
  public A165689() {
    super(1, FINITE, new Z[0]);
    // Rosser and Schoenfeld: pi(x) < 1.25506 x/log(x) < x/10 for x >= 300000.
    final Fast primes = new Fast();
    int count = 0;
    for (int n = 1; n < 300000; ++n) {
      if (primes.isPrime(n)) {
        ++count;
      }
      if (10 * count == n) {
        add(Z.valueOf(n));
      }
    }
  }
}
