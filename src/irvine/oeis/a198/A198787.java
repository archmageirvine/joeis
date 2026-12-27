package irvine.oeis.a198;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A198787 Triangle read by rows: T(n,k) is the number of edges in the (n,k)-Tur\u00e1n graph.
 * @author Gregory Morse
 */
public class A198787 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A198787() {
    super(1, 1, 1, (n, k) -> new Q(Z.valueOf(n).square().subtract(Z.valueOf(n).mod(Z.valueOf(k)).multiply(new Q(n, k).ceiling().square())).subtract(Z.valueOf(k).subtract(Z.valueOf(n).mod(Z.valueOf(k))).multiply(new Q(n, k).floor().square())), 2).toZ());
  }
}
