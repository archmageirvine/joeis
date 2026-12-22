package irvine.oeis.a182;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A182702 Triangle T(n,k) = n*(A000041(n-k)) read by rows, k&gt;=0.
 * @author Gregory Morse
 */
public class A182702 extends LambdaTable {

  /** Construct the sequence. */
  public A182702() {
    super(1, 1, r -> new Integer[] {0, r - 1}, (n, k) -> Functions.PARTITIONS.z(Z.valueOf(n).subtract(k)).multiply(n));
  }
}
