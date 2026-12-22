package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A143228 Triangle read by rows, T(n,k) = p(n) * p(k), where p(n) = the number of partitions of n, for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A143228 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A143228() {
    super(0, 0, 0, (n, k) -> Functions.PARTITIONS.z(n).multiply(Functions.PARTITIONS.z(k)));
  }
}
