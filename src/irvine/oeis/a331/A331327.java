package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A331327 T(n, k) = [x^k] Pochhammer(x, n-k) for n &gt;= 0, 0 &lt;= k &lt;= floor(n/2). Irregular triangle read by rows.
 * @author Gregory Morse
 */
public class A331327 extends LambdaTable {

  /** Construct the sequence. */
  public A331327() {
    super(0, 0, r -> new Integer[] {0, Math.floorDiv(r, 2)}, (n, k) -> Functions.STIRLING1.z(Z.valueOf(n).subtract(k), Z.valueOf(k)).abs());
  }
}
