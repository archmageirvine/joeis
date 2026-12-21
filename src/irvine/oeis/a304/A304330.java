package irvine.oeis.a304;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A304330 T(n, k) = Sum_{j=0..k} (-1)^j*binomial(2*k, j)*(k - j)^(2*n), triangle read by rows, n &gt;= 0 and 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A304330 extends LambdaTable {

  /** Construct the sequence. */
  public A304330() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      Integers.SINGLETON.sum(0, k, j -> Z.NEG_ONE.pow(j).multiply(Functions.BINOMIAL.z(Z.TWO.multiply(k),
        Z.valueOf(j))).multiply(Z.valueOf(k).subtract(j).pow(Z.TWO.multiply(n)))));
  }
}
