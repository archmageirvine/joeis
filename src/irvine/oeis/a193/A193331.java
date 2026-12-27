package irvine.oeis.a193;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A193331 Triangle read by rows: T(n,k) = floor((k-1)*n^2/(2*k)) is an upper bound on the number of edges in the (n-k)-Tur\u00e1n graph.
 * @author Gregory Morse
 */
public class A193331 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A193331() {
    super(1, 1, 1, (n, k) -> new Q(Z.valueOf(k).subtract(1).multiply(Z.valueOf(n).square()), Z.TWO.multiply(k)).floor());
  }
}
