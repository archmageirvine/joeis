package irvine.oeis.a318;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A318105 Triangle read by rows: T(n,k) = (4*n - 3*k)!/((n-k)!^4*k!).
 * @author Gregory Morse
 */
public class A318105 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A318105() {
    super(0, 0, 0, (n, k) -> new Q(Functions.FACTORIAL.z(Z.FOUR.multiply(n).subtract(Z.THREE.multiply(k))), Functions.FACTORIAL.z(Z.valueOf(n).subtract(k)).pow(4).multiply(Functions.FACTORIAL.z(k))).toZ());
  }
}
