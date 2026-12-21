package irvine.oeis.a346;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A346018 Triangle read by rows: T(n,k) is the number of integers m such that 1 &lt;= m &lt;= n and gcd(m,n) &lt;= k, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A346018 extends LambdaTable {

  /** Construct the sequence. */
  public A346018() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) ->
      Integers.SINGLETON.sum(1, n, m -> (Functions.GCD.z(Z.valueOf(m), Z.valueOf(n))
        .compareTo(Z.valueOf(k)) <= 0) ? Z.ONE : Z.ZERO));
  }
}
