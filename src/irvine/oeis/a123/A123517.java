package irvine.oeis.a123;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A123517 Triangle read by rows: T(n,k) = floor(n/k + 1/2) - floor(n/(k + 1/2)) (1&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A123517 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A123517() {
    super(1, 1, 1, (n, k) ->
      new Q(n, k).add(new Q(1, 2)).floor().subtract(new Q(Z.valueOf(n)).divide(new Q(Z.valueOf(k))
        .add(new Q(1, 2))).floor()));
  }
}
