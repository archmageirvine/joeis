package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTable;

/**
 * A154353 Triangle T(n,m) read by rows: T(n,m) = (A008292(n,m) - binomial(n-1,m-1)^2)/2 for n &gt;= 4 and 2 &lt;= m &lt;= n-1.
 * @author Gregory Morse
 */
public class A154353 extends LambdaTable {

  /** Construct the sequence. */
  public A154353() {
    super(4, 4, n -> new Integer[] {2, n - 1}, (n, k) -> Functions.EULERIAN1.z(n, k - 1).subtract(Binomial.binomial(n - 1, k - 1).square()).divide2());
  }
}
