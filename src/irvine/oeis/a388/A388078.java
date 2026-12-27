package irvine.oeis.a388;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A388078 Smallest prime p such that p + 6^i is prime for all i = 1 to n and not for i = n + 1.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A388078 extends FiniteSequence {

  /** Construct the sequence. */
  public A388078() {
    super(1, FINITE, new Z[0]);
    // The powers 6^1,...,6^10 cover all nonzero residues modulo 11.
    final Fast prime = new Fast();
    final long[] first = new long[10];
    int missing = first.length - 1;
    for (long p = 2; missing > 0; p = prime.nextPrime(p)) {
      int n = 0;
      for (long power = 6; prime.isPrime(p + power); power *= 6) {
        ++n;
      }
      if (n > 0 && first[n] == 0) {
        first[n] = p;
        --missing;
      }
    }
    for (int n = 1; n < first.length; ++n) {
      add(Z.valueOf(first[n]));
    }
  }
}
