package irvine.oeis.a298;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A298368 Triangle read by rows: T(n, k) = floor((n-1)/2)*floor(n/2)*floor((k-1)/2)*floor(k/2).
 * @author Gregory Morse
 */
public class A298368 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A298368() {
    super(1, 1, 1, (n, k) ->
      new Q(Z.valueOf(k).subtract(1), 2).floor().multiply(new Q(k, 2).floor())
        .multiply(new Q(Z.valueOf(n).subtract(1), 2).floor()).multiply(new Q(n, 2).floor()));
  }
}
