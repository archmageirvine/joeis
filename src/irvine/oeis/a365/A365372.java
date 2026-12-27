package irvine.oeis.a365;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A365372 Array read by ascending antidiagonals: A(n, k) = n*(k*n^2 - 1) with k &gt; 0.
 * @author Gregory Morse
 */
public class A365372 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A365372() {
    super(1, 1, 1, 1, (n, k) -> Z.valueOf(n).square().multiply(k).subtract(1).multiply(n));
  }
}
