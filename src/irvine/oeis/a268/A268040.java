package irvine.oeis.a268;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A268040 Array y AND NOT x, read by antidiagonals.
 * @author Gregory Morse
 */
public class A268040 extends LambdaArray {

  /** Construct the sequence. */
  public A268040() {
    super(0, 0, 0, 1, (n, k) -> Z.valueOf(k & ~n));
  }
}
