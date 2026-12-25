package irvine.oeis.a361;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A361949 Triangle read by rows. T(n, k) = binomial(3*n - 1, 3*k - 1).
 * @author Gregory Morse
 */
public class A361949 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A361949() {
    super(1, 1, 1, (n, k) -> Functions.BINOMIAL.z(Z.THREE.multiply(n).subtract(1), Z.THREE.multiply(k).subtract(1)));
  }
}
