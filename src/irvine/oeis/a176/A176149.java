package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176149 Triangle T(n, k) = n + 1 - mod(n, k+1) - mod(n, n-k+1), read by rows.
 * @author Gregory Morse
 */
public class A176149 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176149() {
    super(0, 0, 0, (n, k) ->
      Z.valueOf(n).add(1).subtract(Z.valueOf(n).mod(Z.valueOf(k).add(1))).subtract(Z.valueOf(n)
        .mod(Z.valueOf(n).subtract(k).add(1))));
  }
}
