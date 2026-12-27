package irvine.oeis.a322;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A322271 Smallest multiplication factors f, prime or 1, for all b (mod 24), coprime to 24, so that b*f is a nonzero square mod 8 and mod 3.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A322271 extends FiniteSequence {

  protected A322271(final int modulus) {
    super(1, FINITE, new int[0]);
    final boolean[] square = new boolean[modulus];
    for (int k = 1; k < modulus; ++k) {
      if (Functions.GCD.i(k, modulus) == 1) {
        square[k * k % modulus] = true;
      }
    }
    final Fast primes = new Fast();
    for (int b = 1; b < modulus; ++b) {
      if (Functions.GCD.i(b, modulus) == 1) {
        long f = 1;
        while (!square[(int) (b * f % modulus)]) {
          f = primes.nextPrime(f);
        }
        add(Z.valueOf(f));
      }
    }
  }

  /** Construct the sequence. */
  public A322271() {
    this(24);
  }
}
