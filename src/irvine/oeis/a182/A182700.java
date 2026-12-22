package irvine.oeis.a182;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A182700 Triangle T(n,k) = n*A000041(n-k), 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A182700 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A182700() {
    super(0, 0, 0, (n, k) -> Functions.PARTITIONS.z(Z.valueOf(n).subtract(k)).multiply(n));
  }
}
