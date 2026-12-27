package irvine.oeis.a235;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A235716 Average of twin prime pairs n having their decimal expansion of the form abcabc or abcabc0 such that n contains three twin primes as divisors.
 * @author Georg Fischer, Gregory Morse
 */
public class A235716 extends FiniteSequence {

  /** Construct the sequence. */
  public A235716() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    for (int scale = 1001; scale <= 10010; scale *= 10) {
      for (int k = 100; k < 1000; ++k) {
        final int n = k * scale;
        if (prime.isPrime(n - 1) && prime.isPrime(n + 1)) {
          int pairs = 0;
          long prev = 0;
          for (final Z p : Jaguar.factor(n).toZArray()) {
            final long q = p.longValueExact();
            if (prev != 0 && q - prev == 2) {
              ++pairs;
            }
            prev = q;
          }
          if (pairs == 3) {
            add(Z.valueOf(n));
          }
        }
      }
    }
  }
}
