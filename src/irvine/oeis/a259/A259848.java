package irvine.oeis.a259;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A259848 Suffixes of 4818372912366173 (all primes).
 * @author Georg Fischer, Gregory Morse
 */
public class A259848 extends FiniteSequence {

  /** Construct the sequence. */
  public A259848() {
    super(1, FINITE, new Z[0]);
    final long n = 4818372912366173L;
    long mod = 1;
    do {
      mod *= 10;
      add(Z.valueOf(n % mod));
    } while (mod <= n);
  }
}
