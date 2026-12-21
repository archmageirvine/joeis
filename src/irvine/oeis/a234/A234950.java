package irvine.oeis.a234;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A234950 Borel's triangle read by rows: T(n,k) = Sum_{s=k..n} binomial(s,k)*C(n,s), where C(n,s) is an entry in Catalan's triangle A009766.
 * @author Gregory Morse
 */
public class A234950 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A234950() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).add(1), Z.valueOf(n)).multiply(2)
        .multiply(Z.valueOf(n).subtract(k).add(1)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1),
        Z.valueOf(k))), Z.valueOf(k).add(n).add(1).multiply(Z.valueOf(k).add(n).add(2)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
