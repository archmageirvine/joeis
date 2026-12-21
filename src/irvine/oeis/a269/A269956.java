package irvine.oeis.a269;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A269956 Triangle read by rows, T(n,k) = binomial(3*n,n+k) for n&gt;=0 and 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A269956 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A269956() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(Z.THREE.multiply(n), Z.valueOf(n).add(k)));
  }
}
