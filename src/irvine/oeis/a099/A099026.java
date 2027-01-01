package irvine.oeis.a099;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A099026 Array x AND NOT y, read by rising antidiagonals.
 * @author Gregory Morse
 */
public class A099026 extends LambdaArray {

  /** Construct the sequence. */
  public A099026() {
    super(0, 0, 0, 1, (n, k) -> Z.valueOf(n & ~k));
  }
}
