package irvine.oeis.a392;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A392875 a(n) = A019565(n) mod A117366(A276086(n)), where A117366 gives the smallest prime greater than the largest prime dividing n, and A019565 is the base-2 exp-function.
 * @author Gregory Morse
 */
public class A392875 extends LambdaSequence {

  /** Construct the sequence. */
  public A392875() {
    super(0, A392875::compute);
  }

  private static Z compute(final long n) {
    final Z word = Z.valueOf(n);
    final Z modulus = Functions.PRIME.z(1L + word.bitLength());
    Z result = Z.ONE;
    for (int k = 0; k < word.bitLength(); ++k) {
      if (word.testBit(k)) {
        result = result.multiply(Functions.PRIME.z(k + 1)).mod(modulus);
      }
    }
    return result;
  }
}
