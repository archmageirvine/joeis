package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A156984 Triangle T(n, k) = n!*Sum_{j=k..n} (-1)^(j+k)*binomial(k+j, j)/j!, read by rows.
 * @author Gregory Morse
 */
public class A156984 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A156984() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.FACTORIAL.z(n)).multiply(Rationals.SINGLETON.sum(k, n, j -> new Q(Z.NEG_ONE
        .pow(Z.valueOf(j).subtract(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(k).add(j), Z.valueOf(j))),
        Functions.FACTORIAL.z(j))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
