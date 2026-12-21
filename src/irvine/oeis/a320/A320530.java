package irvine.oeis.a320;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A320530 T(n,k) = k^n + k^(n - 2)*n*(n - 1)*(k*(k - 1) + 1)/2 for 0 &lt; k &lt;= n and T(n,0) = A154272(n+1), square array read by antidiagonals upwards.
 * @author Gregory Morse
 */
public class A320530 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A320530() {
    super(0, 0, 0, 1, (n, k) -> {
      final Q value = (Z.valueOf(k).compareTo(Z.valueOf(0)) > 0) ? new Q(Z.valueOf(k).pow(n)).add(new Q(Z.valueOf(k))
        .pow(Z.valueOf(n).subtract(2).longValueExact()).multiply(n).multiply(Z.valueOf(n).subtract(1))
        .multiply(Z.valueOf(k).subtract(1).multiply(k).add(1))
        .divide(2)) : new Q((Z.valueOf(k).equals(Z.valueOf(0)) && (Z.valueOf(n).equals(Z.valueOf(0)) || Z.valueOf(n).equals(Z.valueOf(1)))) ? Z.valueOf(1) : Z.valueOf(0));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
