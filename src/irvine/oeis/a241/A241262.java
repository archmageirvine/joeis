package irvine.oeis.a241;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A241262 Array t(n,k) = binomial(n*k, n+1)/n, where n &gt;= 1 and k &gt;= 2, read by ascending antidiagonals.
 * @author Gregory Morse
 */
public class A241262 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A241262() {
    super(1, 1, 2, 1, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n).multiply(k), Z.valueOf(n).add(1)), n);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
