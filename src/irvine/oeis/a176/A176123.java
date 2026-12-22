package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A176123 Irregular triangle, read by rows, T(n, k) = binomial(n-(k-1),k-1), 1 &lt;= k &lt;= floor(n/2-1).
 * @author Gregory Morse
 */
public class A176123 extends LambdaTable {

  /** Construct the sequence. */
  public A176123() {
    super(4, 4, r -> new Integer[] {1, Math.floorDiv(r - 2, 2)}, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).add(1), Z.valueOf(k).subtract(1)));
  }
}
