package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A360373 Triangular array T read by rows related to the multiplication table.
 * @author Gregory Morse
 */
public class A360373 extends LambdaTable {

  /** Construct the sequence. */
  public A360373() {
    super(1, 1, r -> new Integer[] {1, 2 * r - 1}, (n, k) -> Z.valueOf(k).min(Z.TWO.multiply(n).subtract(k)).multiply(n));
  }
}
