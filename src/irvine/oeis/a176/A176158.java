package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A176158 Triangle read by rows: T(n,m) = (1 + 2 * binomial(n,m))^n for 0 &lt;= m &lt;= n, n &gt;= 0.
 * @author Gregory Morse
 */
public class A176158 extends LambdaTable {

  /** Construct the sequence. */
  public A176158() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(2).add(1).pow(n));
  }
}
