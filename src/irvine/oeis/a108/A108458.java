package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A108458 Triangle read by rows: T(n,k) is the number of set partitions of {1,2,...,n} in which the last block is the singleton {k}, 1&lt;=k&lt;=n; the blocks are ordered with increasing least elements.
 * @author Gregory Morse
 */
public class A108458 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A108458() {
    super(1, 0, 0, (n, k) -> {
      final Q value = Rationals.SINGLETON.sum(0, k,
        i -> (Z.valueOf(n).equals(Z.valueOf(k)) ? new Q(Z.valueOf(1)) : new Q(Z.valueOf(i))
        .pow(Z.valueOf(n).subtract(k).longValueExact())).multiply(Functions.STIRLING2.z(Z.valueOf(k),
        Z.valueOf(i))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
