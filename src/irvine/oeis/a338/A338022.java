package irvine.oeis.a338;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A338022 Triangle T(n,m) = Sum_{i=0..n-m} C(2*m-1,n-i-1)*C(n-i-1,i)*C(n-i-1,n-m-i)/(2*m-1).
 * @author Gregory Morse
 */
public class A338022 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A338022() {
    super(1, 1, 1, (n, k) -> {
      final Q value = Rationals.SINGLETON.sum(0, Z.valueOf(n).subtract(k).longValueExact(),
        i -> new Q(Functions.BINOMIAL.z(Z.valueOf(2).multiply(k).subtract(1), Z.valueOf(n).subtract(i)
        .subtract(1)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(i).subtract(1), Z.valueOf(i)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(i).subtract(1), Z.valueOf(n).subtract(k)
        .subtract(i))), Z.valueOf(2).multiply(k).subtract(1)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
