package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A358131 Triangle T(n,k) read by rows, where each row lists the value of n coins, in cents, using k dimes (10 cents) and n-k quarters (25 cents).
 * @author Gregory Morse
 */
public class A358131 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A358131() {
    super(0, 0, 0, (n, k) -> Z.valueOf(10).multiply(k).add(Z.valueOf(n).subtract(k).multiply(25)));
  }
}
