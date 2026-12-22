package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A363419 Square array read by ascending antidiagonals: T(n,k) = 1/n * [x^k] 1/((1 - x)*(1 - x^2))^(n*k) for n, k &gt;= 1.
 * @author Gregory Morse
 */
public class A363419 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A363419() {
    super(0, 1, 1, 1, (n, k) -> {
      final Q value = new Q(1, n).multiply(Integers.SINGLETON.sum(0, new Q(k, 2).floor().longValueExact(), j -> Z.NEG_ONE
        .pow(Z.valueOf(k).add(j)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).negate().multiply(k),
        Z.valueOf(j))).multiply(Functions.BINOMIAL.z(Z.valueOf(n).negate().multiply(k), Z.valueOf(k)
        .subtract(Z.valueOf(2).multiply(j))))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
