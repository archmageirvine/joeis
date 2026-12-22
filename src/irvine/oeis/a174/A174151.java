package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A174151 Triangle T(n, k) = c(n)/(c(k)*c(n-k)) where c(n) = 12*Product_{j=3..n} ( 12 * binomial(j+2, 4) ) with c(0) = c(1) = 1, read by rows.
 * @author Gregory Morse
 */
public class A174151 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A174151() {
    super(0, 0, 0, (n, k) -> {
      final Q value = (Z.valueOf(k).equals(Z.valueOf(0)) || Z.valueOf(k).equals(Z.valueOf(n))) ? new Q(Z.valueOf(1)) : new Q(Z.valueOf(6).multiply(k), Z.valueOf(k).add(1).pow(2).multiply(Z.valueOf(k).add(2))).multiply(Integers.SINGLETON.product(0, 3, j -> Functions.BINOMIAL.z(Z.valueOf(n).add(j).subtract(1), Z.valueOf(k))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
