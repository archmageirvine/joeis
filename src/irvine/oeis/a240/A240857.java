package irvine.oeis.a240;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A240857 Triangle read by rows: T(0,0) = 0; T(n+1,k) = T(n,k+1), 0 &lt;= k &lt; n; T(n+1,n) = T(n,0); T(n+1,n+1) = T(n,0)+1.
 * @author Gregory Morse
 */
public class A240857 extends LambdaTable {

  /** Construct the sequence. */
  public A240857() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      Z.valueOf(Z.valueOf(n).add(k)
        .add(1).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1, 2)).count())
        .subtract(1));
  }
}
