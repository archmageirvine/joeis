package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A373710 Triangle read by rows: T(n,k) is the area of the square whose vertices divide the sides n of a circumscribed square into integer sections k and n - k, 0 &lt;= k &lt;= floor(n/2).
 * @author Gregory Morse
 */
public class A373710 extends LambdaTable {

  /** Construct the sequence. */
  public A373710() {
    super(0, 0, r -> new Integer[] {0, Math.floorDiv(r, 2)}, (n, k) ->
      Z.valueOf(n).square().add(Z.valueOf(k).square().multiply(2)).subtract(Z.TWO.multiply(n).multiply(k)));
  }
}
