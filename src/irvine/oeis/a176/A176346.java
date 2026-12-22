package irvine.oeis.a176;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176346 A dual remainder symmetrical triangle sequence T(n, m) = 1 + 2*(n+1) - (m+1)*floor((n+1)/(m+1)) - (n-m+1)*floor((n+1)/( n-m+1)), read by rows.
 * @author Gregory Morse
 */
public class A176346 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176346() {
    super(0, 0, 0, (n, k) ->
      Z.TWO.multiply(n).add(3).subtract(Z.valueOf(k).add(1).multiply(new Q(Z.valueOf(n).add(1),
        Z.valueOf(k).add(1)).floor())).subtract(Z.valueOf(n).subtract(k).add(1)
        .multiply(new Q(Z.valueOf(n).add(1), Z.valueOf(n).subtract(k).add(1)).floor())));
  }
}
