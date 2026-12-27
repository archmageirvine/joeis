package irvine.oeis.a048;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A048869 Numbers for which reduced residue system contains as many primes as nonprimes.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A048869 extends FiniteSequence {

  /** Construct the sequence. */
  public A048869() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    int pi = 0;
    // Search bound due to Charles Greathouse.
    for (int n = 1; n <= 52024; ++n) {
      if (prime.isPrime(n)) {
        ++pi;
      }
      if (2 * (pi - Functions.OMEGA.i(n)) == Functions.PHI.i(n)) {
        add(Z.valueOf(n));
      }
    }
  }
}
