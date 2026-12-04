package irvine.oeis.a388;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialDigitArithmetic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A388271 Numbers k, neither squares nor twice squares, such that gcd(A276086(sigma(k)/2), A276086(k)) is equal to A276086(k), where A276086 is the primorial base exp-function, and sigma is the sum of divisors function.
 * A276086(k), where A276086 is the primorial base exp-function, and sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A388271 extends FilterSequence {

  /** Construct the sequence. */
  public A388271() {
    super(1, new A000027(), n -> !n.isSquare() && !(!n.isOdd() && n.divide2().isSquare()) && PrimorialDigitArithmetic.divides(Functions.SIGMA1.z(n).divide2(), n));
  }
}
