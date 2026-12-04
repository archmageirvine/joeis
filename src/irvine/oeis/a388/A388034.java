package irvine.oeis.a388;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialDigitArithmetic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A388034 Numbers k such that gcd(A276086(sigma(k)), A276086(2*k)) = A276086(2*k), where A276086 is the primorial base exp-function, and sigma is the sum of divisors function.
 * base exp-function, and sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A388034 extends FilterSequence {

  /** Construct the sequence. */
  public A388034() {
    super(1, new A000027(), n -> PrimorialDigitArithmetic.divides(Functions.SIGMA1.z(n), n.multiply2()));
  }
}
