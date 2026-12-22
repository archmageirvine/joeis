package irvine.oeis.a120;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A120981 Triangle read by rows: T(n,k) is the number of ternary trees with n edges and having k vertices of outdegree 1 (n &gt;= 0, k &gt;= 0).
 * @author Gregory Morse
 */
public class A120981 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A120981() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(1, Z.valueOf(n).add(1)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(k)))
        .multiply(Rationals.SINGLETON.sum(0, Z.valueOf(n).subtract(k).add(1).longValueExact(),
        j -> new Q(Z.valueOf(3)).pow(Z.valueOf(2).multiply(k).subtract(n).add(Z.valueOf(3)
        .multiply(j)).longValueExact()).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1).subtract(k),
        Z.valueOf(j))).multiply(Functions.BINOMIAL.z(Z.valueOf(j), Z.valueOf(n).subtract(k)
        .subtract(Z.valueOf(2).multiply(j))))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
