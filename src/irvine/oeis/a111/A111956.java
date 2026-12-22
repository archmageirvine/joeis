package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A111956 Triangle read by rows: T(n,k) = gcd(Lucas(n), Lucas(k)), 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A111956 extends LambdaTable {

  /** Construct the sequence. */
  public A111956() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) ->
      Functions.GCD.z(Functions.FIBONACCI.z(Z.valueOf(n).add(1)).add(Functions.FIBONACCI.z(Z.valueOf(n)
        .subtract(1))), Functions.FIBONACCI.z(Z.valueOf(k).add(1)).add(Functions.FIBONACCI.z(Z.valueOf(k)
        .subtract(1)))));
  }
}
