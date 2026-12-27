package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A192335 Numbers n such that phi(n) divides rad(n).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A192335 extends FiniteSequence {

  /** Construct the sequence. */
  public A192335() {
    super(1, FINITE, new Z[0]);
    // Each exponent is at most 2. Two distinct odd primes would give
    // 4 | phi(n); a single odd prime p must satisfy p - 1 | 2.
    for (int n = 1; n <= 36; ++n) {
      if (Functions.RAD.i(n) % Functions.PHI.i(n) == 0) {
        add(Z.valueOf(n));
      }
    }
  }
}
