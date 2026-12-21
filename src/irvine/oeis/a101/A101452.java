package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A101452 Triangle read by rows: T(n,k) is number of noncrossing trees with n edges and having k branches.
 * @author Gregory Morse
 */
public class A101452 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A101452() {
    super(1, 1, 1, (n, k) -> {
      final Q value = new Q(Z.valueOf(2)).pow(Z.valueOf(n).subtract(k).longValueExact()).divide(k)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k).subtract(1)))
        .multiply(Rationals.SINGLETON.sum(1, k, i -> new Q(Z.valueOf(-2)).pow(Z.valueOf(k)
        .subtract(i).longValueExact()).multiply(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(i)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(3).multiply(i), Z.valueOf(i).subtract(1)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
