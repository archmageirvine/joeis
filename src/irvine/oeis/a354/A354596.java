package irvine.oeis.a354;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A354596 Array T(n,k) = k^2 + (2n-4)*floor(k/2)^2, n &gt;= 0, k &gt;= 0, read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A354596 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A354596() {
    super(0, 0, 0, -1, (n, k) ->
      Z.valueOf(k).square().add(Z.TWO.multiply(n).subtract(4).multiply(new Q(k, 2).floor().square())));
  }
}
