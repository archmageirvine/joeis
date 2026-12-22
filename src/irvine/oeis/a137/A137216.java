package irvine.oeis.a137;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A137216 Erlang C queues type triangular sequence based on A122525.
 * @author Gregory Morse
 */
public class A137216 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A137216() {
    super(0, 0, 0, (n, k) -> {
      final Q value = Z.valueOf(k).equals(Z.valueOf(0)) ? new Q(Functions.FACTORIAL.z(n)) : (Z.valueOf(k).equals(Z.valueOf(1)) ? new Q(Z.valueOf(n)).pow(Z.valueOf(n).subtract(1).longValueExact()) : new Q(1, n).multiply(new Q(Z.valueOf(k).pow(Z.valueOf(n).add(1)).multiply(Z.valueOf(n).pow(n))).subtract(new Q(Functions.FACTORIAL.z(n).multiply(Z.valueOf(k).subtract(1))).multiply(Rationals.SINGLETON.sum(0, n, j -> new Q(Z.valueOf(n).pow(j).multiply(Z.valueOf(k).pow(j)), Functions.FACTORIAL.z(j)))))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
