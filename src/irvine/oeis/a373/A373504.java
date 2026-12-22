package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A373504 Triangular array: row n gives the coefficients T(n,k) of powers x^(2k) in the series expansion of ((b^n + b^(-n))/2)^2, where b = x + sqrt(x^2 + 1).
 * @author Gregory Morse
 */
public class A373504 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A373504() {
    super(0, 0, 0, (n, k) -> {
      final Q value = Z.valueOf(k).equals(Z.valueOf(0)) ? new Q(Z.valueOf(1)) : new Q(Z.valueOf(4)).pow(Z.valueOf(k)
        .subtract(1).longValueExact()).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(k), Z.valueOf(2)
        .multiply(k)).multiply(2).subtract(Functions.BINOMIAL.z(Z.valueOf(n).add(k).subtract(1),
        Z.valueOf(2).multiply(k).subtract(1))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
