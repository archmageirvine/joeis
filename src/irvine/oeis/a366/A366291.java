package irvine.oeis.a366;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a353.A353277;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A366291 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A353271(i) = A353271(j) for all i, j &gt;= 1, where A353271(n) is the numerator of n / A005940(1+(3*A156552(n))).
 * @author Gregory Morse
 */
public class A366291 extends RestrictedGrowthTransformSequence {

  // Decode A005940 by jumping from one set bit to the next.
  private static Z decode(final Z word) {
    Z bits = word;
    Z result = Z.ONE;
    int index = 1;
    while (!bits.isZero()) {
      final int zeros = bits.getLowestSetBit();
      index += zeros;
      result = result.multiply(Functions.PRIME.z(index));
      bits = bits.shiftRight(zeros + 1);
    }
    return result;
  }

  private static Z key(final long n) {
    final Z v = Z.valueOf(n);
    return v.divide(v.gcd(decode(A353277.code(n).multiply(3))));
  }

  /** Construct the sequence. */
  public A366291() {
    super(1, new LambdaSequence(1, A366291::key));
  }
}
