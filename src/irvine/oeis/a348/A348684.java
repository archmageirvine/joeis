package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A348684 Triangle read by rows, T(n, k) = 2*n - HammingWeight(k), for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A348684 extends LambdaTable {

  /** Construct the sequence. */
  public A348684() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      Z.TWO.multiply(n)
        .subtract(Z.valueOf(k).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count()));
  }
}
