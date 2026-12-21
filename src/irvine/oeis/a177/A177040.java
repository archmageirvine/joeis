package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A177040 Irregular triangle t(n,m) = binomial(m+1,n-m) read by rows floor((n+1)/2) &lt;= m &lt;= n.
 * @author Gregory Morse
 */
public class A177040 extends LambdaTable {

  /** Construct the sequence. */
  public A177040() {
    super(0, 0, r -> new Integer[] {Math.floorDiv(r + 1, 2), r}, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(k).add(1), Z.valueOf(n).subtract(k)));
  }
}
