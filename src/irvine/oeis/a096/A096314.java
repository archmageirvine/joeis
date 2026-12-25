package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A096314 a(n) = Sum_{1&lt;=k&lt;=n, gcd(n,k)=1} (-1)^(n-k)*Stirling1(n,k).
 * @author Gregory Morse
 */
public class A096314 extends LambdaSequence {

  /** Construct the sequence. */
  public A096314() {
    super(0, A096314::sum);
  }

  private static Z sum(final long n) {
    Z result = Z.ZERO;
    for (long k = 1; k <= n; ++k) {
      if (Functions.GCD.l(n, k) == 1) {
        result = result.add(Functions.STIRLING1.z(n, k).abs());
      }
    }
    return result;
  }
}
