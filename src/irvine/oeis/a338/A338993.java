package irvine.oeis.a338;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A338993 Triangle read by rows: T(n,k) is the number of k-permutations of {1,...,n} that form a nontrivial arithmetic progression, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A338993 extends LambdaTable {

  /** Construct the sequence. */
  public A338993() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) ->
      Z.valueOf(k).equals(Z.ONE) ? Z.valueOf(n) : Integers.SINGLETON.sum(1, new Q(Z.valueOf(n)
        .subtract(1), Z.valueOf(k).subtract(1)).floor().longValueExact(), r -> Z.valueOf(n)
        .subtract(Z.valueOf(k).subtract(1).multiply(r)).multiply(2)));
  }
}
