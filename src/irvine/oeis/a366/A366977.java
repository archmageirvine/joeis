package irvine.oeis.a366;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A366977 Array T(n,k), n &gt;= 1, k &gt;= 0, read by antidiagonals downwards, where  T(n,k) = Sum_{j=1..n} binomial(floor(n/j)+k,k+1).
 * @author Gregory Morse
 */
public class A366977 extends LambdaArray {

  /** Construct the sequence. */
  public A366977() {
    super(1, (n, k) -> {
      Z sum = Z.ZERO;
      for (int j = 1; j <= n + 1; ++j) {
        sum = sum.add(Functions.BINOMIAL.z((n + 1) / j + (long) k, k + 1));
      }
      return sum;
    });
  }
}
