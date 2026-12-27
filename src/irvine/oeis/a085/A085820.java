package irvine.oeis.a085;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A085820 Possible two-digit endings of primes (with leading zeros).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A085820 extends FiniteSequence {

  /** Construct the sequence. */
  public A085820() {
    super(1, FINITE, new Z[0]);
    // Endings of primes with two or more digits.
    for (int k = 1; k < 100; ++k) {
      if (Functions.GCD.i(k, 100) == 1) {
        add(Z.valueOf(k));
      }
    }
  }
}
