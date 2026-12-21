package irvine.oeis.a103;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A103450 A figurate number triangle read by rows.
 * @author Gregory Morse
 */
public class A103450 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A103450() {
    super(0, 0, 0, (n, k) -> {
      final Q value = Z.valueOf(k).equals(Z.valueOf(0)) ? new Q(Z.valueOf(1)) : new Q(Functions.BINOMIAL.z(Z.valueOf(n),
        Z.valueOf(k)).multiply(Z.valueOf(k).add(1).multiply(n).subtract(Z.valueOf(k).pow(2))), n);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
