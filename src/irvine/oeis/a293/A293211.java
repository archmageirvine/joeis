package irvine.oeis.a293;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A293211 Triangle T(n,k) is the number of permutations on n elements with at least one k-cycle for 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A293211 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A293211() {
    super(1, 1, 1, (n, k) -> {
      final Q value = new Q(Functions.FACTORIAL.z(n)).multiply(Rationals.SINGLETON.sum(1, new Q(n,
        k).floor().longValueExact(), j -> new Q(Z.NEG_ONE.pow(Z.valueOf(j).add(1))).multiply(new Q(1, k)
        .pow(j)).divide(Functions.FACTORIAL.z(j))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
