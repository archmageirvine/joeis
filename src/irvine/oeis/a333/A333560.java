package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A333560 Square array read by antidiagonals: T(n,k) = Sum_{j = 0..n*k} binomial(n+j-1,j)*2^j; n,k &gt;= 0.
 * @author Gregory Morse
 */
public class A333560 extends LambdaArray {

  /** Construct the sequence. */
  public A333560() {
    super(0, 0, 0, 1, (n, k) -> {
      Z sum = Z.ONE;
      for (long j = 1; j <= (long) n * k; ++j) {
        sum = sum.add(Functions.BINOMIAL.z(n + j - 1, j).shiftLeft(j));
      }
      return sum;
    });
  }
}
