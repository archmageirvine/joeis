package irvine.oeis.a176;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176298 Triangle T(n,k) = 1 + n - floor(n/(k+1)) - floor(n/(n-k+1)) read by rows.
 * @author Gregory Morse
 */
public class A176298 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176298() {
    super(0, 0, 0, (n, k) ->
      Z.ONE.add(n).subtract(new Q(n, Z.valueOf(k).add(1)).floor()).subtract(new Q(n, Z.valueOf(n)
        .subtract(k).add(1)).floor()));
  }
}
