package irvine.oeis.a128;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A128622 Triangle T(n, k) = A128064(unsigned) * A128174, read by rows.
 * @author Gregory Morse
 */
public class A128622 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A128622() {
    super(1, 1, 1, (n, k) -> Z.valueOf(n).subtract(Z.valueOf(n).add(k).mod(Z.TWO)));
  }
}
