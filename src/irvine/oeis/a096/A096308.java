package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A096308 a(n) = Sum_{d divides n} (-1)^(n-d)*Stirling1(n,d).
 * @author Gregory Morse
 */
public class A096308 extends LambdaSequence {

  /** Construct the sequence. */
  public A096308() {
    super(1, A096308::sum);
  }

  private static Z sum(final long n) {
    Z result = Z.ZERO;
    for (long k = 1; k <= n; ++k) {
      if (n % k == 0) {
        result = result.add(Functions.STIRLING1.z(n, k).abs());
      }
    }
    return result;
  }
}
