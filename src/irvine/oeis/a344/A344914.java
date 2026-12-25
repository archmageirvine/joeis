package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A344914 T(n, k) = 2^(3*k)*(n - 3*k)!, for n &gt;= 0 and 0 &lt;= k &lt;= floor(n/3). Triangle read by rows.
 * @author Gregory Morse
 */
public class A344914 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A344914() {
    super(0, 0, 1, 0, n -> Math.floorDiv(n, 3), (n, k) -> Z.TWO.pow(Z.THREE.multiply(k)).multiply(Functions.FACTORIAL.z(Z.valueOf(n).subtract(Z.THREE.multiply(k)))));
  }
}
