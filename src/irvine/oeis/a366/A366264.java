package irvine.oeis.a366;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A366264 Inverse of A366263, where A366263 is the Doudna sequence permuted by Blue code.
 * @author Gregory Morse
 */
public class A366264 extends LambdaSequence {

  /** Construct the sequence. */
  public A366264() {
    super(1, A366264::inverse);
  }

  private static Z inverse(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    Z result = Z.ZERO;
    int extra = 0;
    for (final Z p : fs.toZArray()) {
      final int exponent = fs.getExponent(p);
      final int start = Functions.PRIME_PI.i(p) - 1 + extra;
      for (int k = 0; k < exponent; ++k) {
        // The inverse Blue transform substitutes 1 + x for x over GF(2).
        Z poly = Z.ONE;
        int bits = start + k;
        while (bits != 0) {
          final int low = Integer.lowestOneBit(bits);
          poly = poly.xor(poly.shiftLeft(low));
          bits ^= low;
        }
        result = result.xor(poly);
      }
      extra += exponent;
    }
    return result;
  }
}
