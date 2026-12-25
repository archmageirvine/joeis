package irvine.oeis.a091;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A091264 Matrix defined by a(n,k) = 2^n + (k-1), read by antidiagonals.
 * @author Gregory Morse
 */
public class A091264 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A091264() {
    super(0, 0, 0, 1, (n, k) -> Z.ONE.shiftLeft(n).add(Z.valueOf(k).subtract(1)));
  }
}
