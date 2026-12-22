package irvine.oeis.a345;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A345033 Square array T(n,k), n &gt;= 1, k &gt;= 0, read by antidiagonals downwards, where T(n,k) = Sum_{j=1..n} (-k)^(floor(n/j) - 1).
 * @author Gregory Morse
 */
public class A345033 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A345033() {
    super(1, 1, 0, -1, (n, k) -> {
      final Q value = Rationals.SINGLETON.sum(1, n, j -> new Q(Z.valueOf(k).negate()).pow(new Q(n, j).floor()
        .subtract(1).longValueExact()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
