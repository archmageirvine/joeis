package irvine.oeis.a182;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A182729 Square array T(n,k) = (n*k-1)*A000041(n) read by antidiagonals upwards.
 * @author Gregory Morse
 */
public class A182729 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A182729() {
    super(1, 1, 1, 1, (n, k) -> Z.valueOf(n).multiply(k).subtract(1).multiply(Functions.PARTITIONS.z(n)));
  }
}
