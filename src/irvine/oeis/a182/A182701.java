package irvine.oeis.a182;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A182701 Triangle T(n,k) = n*A000041(n-k) read by rows, 1 &lt;= k &lt;= n. Sum of the parts of all partitions of n that contain k as a part.
 * @author Gregory Morse
 */
public class A182701 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A182701() {
    super(1, 1, 1, (n, k) -> Functions.PARTITIONS.z(Z.valueOf(n).subtract(k)).multiply(n));
  }
}
