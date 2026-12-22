package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176286 Triangle T(n,k) = 1 + 2*k*(n-k)*(k^2 -n*k +2*n^2) read by rows.
 * @author Gregory Morse
 */
public class A176286 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176286() {
    super(0, 0, 0, (n, k) ->
      Z.valueOf(n).pow(4).subtract(Z.valueOf(n).subtract(k).pow(4)).subtract(Z.valueOf(k).pow(4)).add(1));
  }
}
