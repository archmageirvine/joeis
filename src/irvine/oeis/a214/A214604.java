package irvine.oeis.a214;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A214604 Odd numbers by transposing the right half of A176271, triangle read by rows: T(n,k) = A176271(n - 1 + k, n), 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A214604 extends LambdaTable {

  /** Construct the sequence. */
  public A214604() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> Z.valueOf(n).add(k).square().subtract(n).subtract(Z.THREE.multiply(k)).add(1));
  }
}
