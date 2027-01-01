package irvine.oeis.a182;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaArray;

/**
 * A182728 Array T(n,k) = n*k*A000041(n) read by antidiagonals, n,k &gt;= 1.
 * @author Gregory Morse
 */
public class A182728 extends LambdaArray {

  /** Construct the sequence. */
  public A182728() {
    super(1, 1, 1, 1, (n, k) -> Functions.PARTITIONS.z(n).multiply(n).multiply(k));
  }
}
