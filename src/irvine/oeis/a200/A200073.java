package irvine.oeis.a200;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A200073 Coefficients of a generalized Jaco-Lucas polynomial (odd indices) read by rows.
 * @author Gregory Morse
 */
public class A200073 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A200073() {
    super(0, 0, 0, (n, k) -> {
      final Q value = Rationals.SINGLETON.sum(0, n, j -> new Q(Z.valueOf(2).multiply(n).add(1)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).add(1).subtract(j), Z.valueOf(j)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(j), Z.valueOf(k))), Z.valueOf(2).multiply(n).add(1)
        .subtract(j)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
