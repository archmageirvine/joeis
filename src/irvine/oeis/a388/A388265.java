package irvine.oeis.a388;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialDigitArithmetic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A388265 Numbers k for which gcd(A276086(sigma(k)-k), A276086(k)) is equal to A276086(k), where A276086 is the primorial base exp-function, and sigma is the sum of divisors function.
 * primorial base exp-function, and sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A388265 extends FilterSequence {

  /** Construct the sequence. */
  public A388265() {
    super(1, new A000027(), n -> PrimorialDigitArithmetic.divides(Functions.SIGMA1.z(n).subtract(n), n));
  }
}
