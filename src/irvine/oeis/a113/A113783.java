package irvine.oeis.a113;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A113783 Differences in indices of palindromic five-digit primes.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A113783 extends FiniteSequence {

  /** Construct the sequence. */
  public A113783() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    int index = 0;
    int previous = 0;
    for (long p = prime.nextPrime(9999); p < 100000; p = prime.nextPrime(p)) {
      ++index;
      if (Functions.REVERSE.l(p) == p) {
        if (previous != 0) {
          add(Z.valueOf(index - previous));
        }
        previous = index;
      }
    }
  }
}
