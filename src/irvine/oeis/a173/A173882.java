package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A173882 Triangle T(n, k) = A090443(n-1)/(A090443(k-1)*A090443(n-k-1)) read by rows.
 * @author Gregory Morse
 */
public class A173882 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A173882() {
    super(0, 0, 0, (n, k) -> {
      final Q value = (Z.valueOf(k).equals(Z.valueOf(0)) || Z.valueOf(k).equals(Z.valueOf(n))) ? new Q(Z.valueOf(1)) : new Q(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k).subtract(1)).multiply(2).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(k).add(1))).multiply(Z.valueOf(n).subtract(k)), Z.valueOf(n).subtract(k).add(1));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
