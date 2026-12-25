package irvine.oeis.a253;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A253091 List of ternary words obtained by expanding (1+2x)^n mod 3 and reading the coefficients starting with the constant term.
 * @author Gregory Morse
 */
public class A253091 extends LambdaSequence {

  /**
   * Encode the coefficient residues of (1+2x)^n.
   * @param n exponent
   * @param base radix for the encoded word
   * @param reverse whether to start at the highest power
   * @return encoded coefficients
   */
  public static Z encode(final long n, final int base, final boolean reverse) {
    Z value = Z.ZERO;
    for (long j = 0; j <= n; ++j) {
      final long k = reverse ? n - j : j;
      final long c = Binomial.binomial(n, k).mod(3);
      value = value.multiply(base).add((k & 1) == 0 ? c : 2 * c % 3);
    }
    return value;
  }

  /** Construct the sequence. */
  public A253091() {
    super(0, n -> encode(n, 10, false));
  }
}
