package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A329146 Triangle read by rows: T(n,k) is the number of subsets of {1,...,n} such that the difference between any two elements is k or greater,  1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A329146 extends LambdaTable {

  /** Construct the sequence. */
  public A329146() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) ->
      Integers.SINGLETON.sum(0, new Q(n, k).ceiling().longValueExact(),
        j -> Functions.BINOMIAL.z(Z.valueOf(n).subtract(Z.valueOf(k).subtract(1).multiply(Z.valueOf(j)
        .subtract(1))), Z.valueOf(j))));
  }
}
