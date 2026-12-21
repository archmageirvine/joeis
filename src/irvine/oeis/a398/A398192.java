package irvine.oeis.a398;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A398192 Triangle read by rows: T(n, k) = n! * Sum_{j=0..n-k} n^j / j!.
 * @author Gregory Morse
 */
public class A398192 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A398192() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.FACTORIAL.z(n)).multiply(Rationals.SINGLETON.sum(0, Z.valueOf(n)
        .subtract(k).longValueExact(), j -> new Q(Z.valueOf(n).pow(j), Functions.FACTORIAL.z(j))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
