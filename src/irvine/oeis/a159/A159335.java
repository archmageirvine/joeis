package irvine.oeis.a159;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A159335 Triangle read by rows: numerator of n/binomial(n,m).
 * @author Gregory Morse
 */
public class A159335 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A159335() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(n, Functions.GCD.z(Z.valueOf(n), Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
