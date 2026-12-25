package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A101372 Triangle read by rows: T(n,k) is number of leaves at level k in all noncrossing rooted trees on n+1 nodes.
 * @author Gregory Morse
 */
public class A101372 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A101372() {
    super(1, 1, 1, (n, k) -> new Q(Z.TWO.pow(Z.valueOf(k).subtract(1))).multiply(new Q(Z.THREE.multiply(k).subtract(1), Z.TWO.multiply(n).add(k).subtract(1))).multiply(Functions.BINOMIAL.z(Z.THREE.multiply(n).subtract(2), Z.valueOf(n).subtract(k))).toZ());
  }
}
