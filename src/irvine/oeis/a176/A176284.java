package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176284 Triangle T(n,k) = 1 + 3*n*k*(n-k) read by rows.
 * @author Gregory Morse
 */
public class A176284 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176284() {
    super(0, 0, 0, (n, k) -> Z.THREE.multiply(n).multiply(k).multiply(Z.valueOf(n).subtract(k)).add(1));
  }
}
