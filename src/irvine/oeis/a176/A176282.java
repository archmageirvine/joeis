package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176282 Triangle T(n,k) = 1 + A000330(n) - A000330(k) - A000330(n-k), read by rows.
 * @author Gregory Morse
 */
public class A176282 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176282() {
    super(0, 0, 0, (n, k) -> Z.valueOf(n).add(1).multiply(k).multiply(Z.valueOf(n).subtract(k)).add(1));
  }
}
