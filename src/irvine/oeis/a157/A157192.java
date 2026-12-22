package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A157192 Triangle T(n, k) = 2^(n+k-2)*prime(k) + (n mod 2) if k &lt;= floor(n/2) otherwise 2^(2*n-k-2)*prime(n-k) + (n mod 2), with T(n, 0) = T(n, n) = 1, read by rows.
 * @author Gregory Morse
 */
public class A157192 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A157192() {
    super(0, 0, 0, (n, k) -> {
      final Q value = (Z.valueOf(k).equals(Z.valueOf(0)) || Z.valueOf(k).equals(Z.valueOf(n))) ? new Q(Z.valueOf(1)) : ((Z.valueOf(k).compareTo(new Q(n, 2).floor()) <= 0) ? new Q(Functions.PRIME.z(k)).multiply(new Q(Z.valueOf(2)).pow(Z.valueOf(n).add(k).subtract(2).longValueExact())).add(Z.valueOf(n).mod(Z.valueOf(2))) : new Q(Functions.PRIME.z(Z.valueOf(n).subtract(k))).multiply(new Q(Z.valueOf(2)).pow(Z.valueOf(n).subtract(k).add(n).subtract(2).longValueExact())).add(Z.valueOf(n).mod(Z.valueOf(2))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
