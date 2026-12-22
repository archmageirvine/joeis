package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A343863 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where T(n,k) = (n!)^k * Sum_{j=1..n} (1/j!)^k.
 * @author Gregory Morse
 */
public class A343863 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A343863() {
    super(0, 0, 0, -1, (n, k) -> {
      final Q value = Rationals.SINGLETON.sum(0, n, j -> new Q(Functions.FACTORIAL.z(n), Functions.FACTORIAL.z(j))
        .pow(k));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
