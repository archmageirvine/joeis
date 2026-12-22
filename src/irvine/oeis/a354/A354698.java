package irvine.oeis.a354;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A354698 T(n,k) is the number of points with integer coordinates strictly inside the triangle with vertices (0,0), (n,0), (n,k), where T(n,k) is a triangle read by rows, 2 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A354698 extends LambdaTable {

  /** Construct the sequence. */
  public A354698() {
    super(2, 2, r -> new Integer[] {2, r}, (n, k) ->
      Integers.SINGLETON.sum(1, Z.valueOf(n).subtract(1).longValueExact(), i -> Integers.SINGLETON.sum(1,
        Z.valueOf(k).subtract(1).longValueExact(), j -> (new Q(i, j).compareTo(new Q(n,
        k)) > 0) ? Z.ONE : Z.ZERO)));
  }
}
