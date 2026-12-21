package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A303990 Triangle, read by rows: n^k * k^n, for n &gt;= 1 and k = 1..n.
 * @author Gregory Morse
 */
public class A303990 extends LambdaTable {

  /** Construct the sequence. */
  public A303990() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> Z.valueOf(n).pow(k).multiply(Z.valueOf(k).pow(n)));
  }
}
