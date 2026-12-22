package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A325982 Triangle read by rows: T(n, k) = binomial(n - 1, k - 1) - binomial(n - k - 1, k - 1) + 1, with n &gt;= 1 and 0 &lt;= k &lt; n/2.
 * @author Gregory Morse
 */
public class A325982 extends LambdaTable {

  /** Construct the sequence. */
  public A325982() {
    super(1, 1, r -> new Integer[] {0, Math.floorDiv(r - 1, 2)}, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k).subtract(1))
        .subtract(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).subtract(1), Z.valueOf(k).subtract(1)))
        .add(1));
  }
}
