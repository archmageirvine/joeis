package irvine.oeis.a394;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A394442 Triangle read by rows: T(n, k) = Sum_{j=0..k} 2^(n - j) * j! * Stirling2(n, j).
 * @author Gregory Morse
 */
public class A394442 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A394442() {
    super(0, 0, 0, (n, k) -> {
      final Q value = Rationals.SINGLETON.sum(0, k, j -> new Q(Z.valueOf(2)).pow(Z.valueOf(n)
        .subtract(j).longValueExact()).multiply(Functions.FACTORIAL.z(j))
        .multiply(Functions.STIRLING2.z(Z.valueOf(n), Z.valueOf(j))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
