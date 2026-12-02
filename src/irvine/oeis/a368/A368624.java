package irvine.oeis.a368;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A368624 a(n) = Sum_{k = 1..n} (-1)^(n+k) * gcd(2*k, n).
 * @author Gregory Morse
 */
public class A368624 extends LambdaSequence {

  /** Construct the sequence. */
  public A368624() {
    super(1, n -> {
      Z result = Z.ZERO;
      final long limit = (long) n;
      for (long k = 1L; k <= limit; ++k) {
        result = result.add(Z.ONE.negate().pow((long) n + k).multiply(Z.TWO.multiply(Z.valueOf(k)).gcd(Z.valueOf(n))));
      }
      return result;
    });
  }
}
