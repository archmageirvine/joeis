package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A109822 Triangle read by rows: T(n,1)=1, T(n,k) = T(n-1,k) + (n-1)T(n-1, k-1) for 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A109822 extends LambdaTable {

  /** Construct the sequence. */
  public A109822() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) ->
      Integers.SINGLETON.sum(0, Z.valueOf(k).subtract(1).longValueExact(),
        i -> Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(n).subtract(i)).abs()));
  }
}
