package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A354977 Triangle read by rows. T(n, k) = Sum_{j=0..n}((-1)^(n-j)*binomial(n, j)*j^(n+k)) / n!.
 * @author Gregory Morse
 */
public class A354977 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A354977() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Integers.SINGLETON.sum(0, n, j -> Z.NEG_ONE.pow(Z.valueOf(n).subtract(j))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(j))).multiply(Z.valueOf(j)
        .pow(Z.valueOf(n).add(k)))), Functions.FACTORIAL.z(n));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
