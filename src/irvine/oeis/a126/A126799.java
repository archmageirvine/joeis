package irvine.oeis.a126;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A126799 Triangle read by rows, 1 &lt;= m &lt;= n: t(n,m) = gcd(s(n,m), S(n,m)), where s(n,m) is an unsigned Stirling number of the first kind and S(n,m) is a Stirling number of the second kind.
 * @author Gregory Morse
 */
public class A126799 extends LambdaTable {

  /** Construct the sequence. */
  public A126799() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) ->
      Functions.GCD.z(Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(k)).abs(),
        Functions.STIRLING2.z(Z.valueOf(n), Z.valueOf(k))));
  }
}
