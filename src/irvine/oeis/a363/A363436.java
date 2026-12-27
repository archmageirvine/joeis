package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A363436 Array read by ascending antidiagonals: A(n, k) = k*n^2, with k &gt;= 0.
 * @author Gregory Morse
 */
public class A363436 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A363436() {
    super(0, 0, 0, 1, (n, k) -> Z.valueOf(n).square().multiply(k));
  }
}
