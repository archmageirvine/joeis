package irvine.oeis.a155;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A155194 Triangle read by rows: t(n,m)=If[m*(n - m) == 0, 1, n!*(1 - 1/Binomial[n, m])].
 * @author Gregory Morse
 */
public class A155194 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A155194() {
    super(0, 0, 0, (n, k) -> {
      final Q value = Z.valueOf(n).subtract(k)
        .multiply(k).equals(Z.valueOf(0)) ? new Q(Z.valueOf(1)) : new Q(Functions.FACTORIAL.z(n))
        .multiply(new Q(Z.valueOf(1)).subtract(new Q(1, Functions.BINOMIAL.z(Z.valueOf(n),
        Z.valueOf(k)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
