package irvine.oeis.a368;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A368826 Square array T(n,k) = 3*2^k - n read by ascending antidiagonals.
 * @author Gregory Morse
 */
public class A368826 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A368826() {
    super(0, 0, 0, 1, (n, k) -> Z.ONE.shiftLeft(k).multiply(3).subtract(n));
  }
}
