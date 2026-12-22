package irvine.oeis.a348;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A348388 Irregular triangle read by rows: T(n, k) = floor((n-k)/k), for k = 1, 2, ..., floor(n/2) and n &gt;= 2.
 * @author Gregory Morse
 */
public class A348388 extends LambdaTable {

  /** Construct the sequence. */
  public A348388() {
    super(2, 2, r -> new Integer[] {1, Math.floorDiv(r, 2)}, (n, k) -> new Q(Z.valueOf(n).subtract(k), k).floor());
  }
}
