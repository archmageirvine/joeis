package irvine.oeis.a110;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A110098 Triangle read by rows: T(n,k) (0 &lt;= k &lt;= n) is the number of Delannoy paths of length n, having k return steps to the line y = x from the line y = x+1 (i.e., E steps from the line y=x+1 to the line y = x).
 * @author Gregory Morse
 */
public class A110098 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A110098() {
    super(0, 0, 0, (n, k) -> {
      final Q value = Z.valueOf(k).equals(Z.valueOf(n)) ? new Q(Z.valueOf(1)) : new Q(Z.valueOf(2).multiply(k).add(1),
        Z.valueOf(n).subtract(k)).multiply(Integers.SINGLETON.sum(0, Z.valueOf(n)
        .subtract(k).longValueExact(), j -> Functions.BINOMIAL.z(Z.valueOf(n).subtract(k), Z.valueOf(j))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(k).add(j), Z.valueOf(n).subtract(k)
        .subtract(1)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
