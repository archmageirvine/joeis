package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A174301 A symmetrical triangle: T(n,k) = binomial(n, k)*if(floor(n/2) greater than or equal to k then 4^k, otherwise 4^(n-k)).
 * @author Gregory Morse
 */
public class A174301 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A174301() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))).multiply((new Q(n, 2).floor()
        .compareTo(Z.valueOf(k)) >= 0) ? new Q(Z.valueOf(4).pow(k)) : new Q(Z.valueOf(4))
        .pow(Z.valueOf(n).subtract(k).longValueExact()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
