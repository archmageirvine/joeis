package irvine.oeis.a257;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A257500 Numbers that cannot be expressed as the sum of distinct odd composite numbers.
 * @author Georg Fischer, Gregory Morse
 */
public class A257500 extends FiniteSequence {

  /** Construct the sequence. */
  public A257500() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    Z sums = Z.ONE;
    // Successive odd composites differ by at most 6 (consider multiples of 3).
    // A run of n + 6 sums therefore extends indefinitely by adding each
    // subsequent odd composite, while sums below n are already final.
    for (int n = 9; ; n += 2) {
      if (!prime.isPrime(n)) {
        sums = sums.or(sums.shiftLeft(n));
        int run = 0;
        for (int k = 1; k < sums.bitLength(); ++k) {
          run = sums.testBit(k) ? run + 1 : 0;
          if (run == n + 6 && k - run <= n) {
            for (int j = 1; j <= k - run; ++j) {
              if (!sums.testBit(j)) {
                add(Z.valueOf(j));
              }
            }
            return;
          }
        }
      }
    }
  }
}
