package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A193871 Square array T(n,k) = k^n - k + 1 read by antidiagonals.
 * @author Gregory Morse
 */
public class A193871 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A193871() {
    super(1, 1, 1, 1, (n, k) -> Z.valueOf(k).pow(n).subtract(k - 1));
  }
}
