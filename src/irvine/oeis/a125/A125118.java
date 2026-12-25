package irvine.oeis.a125;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A125118 Triangle read by rows: T(n,k) = value of the n-th repunit in base (k+1) representation, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A125118 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A125118() {
    super(1, 1, 1, (n, k) -> new Q(Z.valueOf(k).add(1).pow(n).subtract(1), k).toZ());
  }
}
