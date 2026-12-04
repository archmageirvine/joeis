package irvine.oeis.a388;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialDigitArithmetic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A388036 Numbers k such that gcd(A276086(sigma(k)), A276086(3*k)) = A276086(3*k), where A276086 is the primorial base exp-function, and sigma is the sum of divisors function.
 * base exp-function, and sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A388036 extends FilterSequence {

  /** Construct the sequence. */
  public A388036() {
    super(1, new A000027(), n -> PrimorialDigitArithmetic.divides(Functions.SIGMA1.z(n), n.multiply(3)));
  }
}
