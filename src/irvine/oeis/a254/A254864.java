package irvine.oeis.a254;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A254864 Triangular array, T(n,k) = n! / (n-floor(n/3^k))!, read by rows.
 * @author Gregory Morse
 */
public class A254864 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A254864() {
    super(1, 1, 1, (n, k) -> new Q(Functions.FACTORIAL.z(n), Functions.FACTORIAL.z(Z.valueOf(n).subtract(new Q(n, Z.THREE.pow(k)).floor()))).toZ());
  }
}
