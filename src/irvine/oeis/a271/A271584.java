package irvine.oeis.a271;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A271584 Irregular triangle read by rows: alternate (k-1)*k, k^2, for k = 0 to n.
 * @author Gregory Morse
 */
public class A271584 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A271584() {
    super(0, 0, 1, 0, n -> n / 2, (n, k) -> Z.valueOf(k).multiply(k - 1 + (n & 1)));
  }
}
