package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A320327 Triangle T(n,m) = C(2*n,m)*C(2*n-1,n), 0 &lt;= m &lt;= 2*n, n &gt;= 0.
 * @author Gregory Morse
 */
public class A320327 extends LambdaTable {

  /** Construct the sequence. */
  public A320327() {
    super(0, 0, r -> new Integer[] {0, 2 * r}, (n, k) ->
      Functions.BINOMIAL.z(Z.TWO.multiply(n), Z.valueOf(k)).multiply(Functions.BINOMIAL.z(Z.TWO
        .multiply(n).subtract(1), Z.valueOf(n))));
  }
}
