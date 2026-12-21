package irvine.oeis.a321;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A321368 Triangular array read by rows: T(n, k) is the number of (i, j), ordered pairs of integers, satisfying 1 &lt;= i &lt; j &lt;= n and floor(n * (1/i - 1/j)) = k; n &gt;= 1, 0 &lt;= k &lt; n.
 * @author Gregory Morse
 */
public class A321368 extends LambdaTable {

  /** Construct the sequence. */
  public A321368() {
    super(1, 1, r -> new Integer[] {0, r - 1}, (n, k) ->
      Integers.SINGLETON.sum(1, Z.valueOf(n).subtract(1).longValueExact(),
        i -> Integers.SINGLETON.sum(Z.valueOf(i).add(1).longValueExact(), n, j -> new Q(Z.valueOf(n))
        .multiply(new Q(1, i).subtract(new Q(1, j))).floor().equals(Z.valueOf(k)) ? Z.ONE : Z.ZERO)));
  }
}
