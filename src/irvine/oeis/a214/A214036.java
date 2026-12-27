package irvine.oeis.a214;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A214036 Numbers k such that floor(sqrt(1)) + floor(sqrt(2)) + floor(sqrt(3)) + ... + floor(sqrt(k)) is prime.
 * @author Georg Fischer, Gregory Morse
 */
public class A214036 extends FiniteSequence {

  /** Construct the sequence. */
  public A214036() {
    super(1, FINITE, new Z[0]);
    // If m = floor(sqrt(k)) > 6, the sum is divisible by m/gcd(m, 6).
    long sum = 0;
    for (int k = 1; k < 49; ++k) {
      sum += Functions.SQRT.i(k);
      if (Z.valueOf(sum).isProbablePrime()) {
        add(Z.valueOf(k));
      }
    }
  }
}
