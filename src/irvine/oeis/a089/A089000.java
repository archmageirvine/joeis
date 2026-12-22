package irvine.oeis.a089;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A089000 Square table, read by antidiagonals, of coefficients T(k,n) (row k; column n) defined by: T(k,n) = k*T(k,n-1)+ n; T(k,0) = 0.
 * @author Gregory Morse
 */
public class A089000 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A089000() {
    super(0, 0, 0, 1, (n, k) -> {
      final Q value = Rationals.SINGLETON.sum(0, n, j -> new Q(Z.valueOf(j)).multiply(new Q(Z.valueOf(k))
        .pow(Z.valueOf(n).subtract(j).longValueExact())));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
