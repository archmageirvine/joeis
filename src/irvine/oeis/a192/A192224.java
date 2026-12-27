package irvine.oeis.a192;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A192224 P-integers: n such that the first phi(n) primes coprime to n form a reduced residue system modulo n, where phi is Euler's totient function A000010.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A192224 extends FiniteSequence {

  /** Construct the sequence. */
  public A192224() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    // Yang and Togbe proved Pomerance's conjecture.
    for (int n = 2; n <= 30; ++n) {
      final boolean[] seen = new boolean[n];
      int remaining = Functions.PHI.i(n);
      for (long p = 2; remaining > 0; p = prime.nextPrime(p)) {
        if (n % p != 0) {
          final int r = (int) (p % n);
          if (seen[r]) {
            break;
          }
          seen[r] = true;
          --remaining;
        }
      }
      if (remaining == 0) {
        add(Z.valueOf(n));
      }
    }
  }
}
