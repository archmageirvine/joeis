package irvine.oeis.a293;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A293500 Number of orientable strings of length n using a maximum of k colors, array read by descending antidiagonals, T(n,k) for n &gt;= 1 and k &gt;= 1.
 * @author Gregory Morse
 */
public class A293500 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A293500() {
    super(1, 1, 1, -1, (n, k) -> {
      final Q value = new Q(Z.valueOf(k).pow(n)).subtract(new Q(Z.valueOf(k)).pow(new Q(n,
        2).ceiling().longValueExact())).divide(2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
