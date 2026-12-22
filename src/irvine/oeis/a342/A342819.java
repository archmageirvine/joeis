package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A342819 Table read by ascending antidiagonals: T(k, n) is the number of distinct values of the magic constant in a perimeter-magic k-gon of order n.
 * @author Gregory Morse
 */
public class A342819 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A342819() {
    super(3, 3, 3, 1, (n, k) ->
      Z.valueOf(k).subtract(2).multiply(n).add(Z.valueOf(n).mod(Z.TWO).subtract(1).multiply(Z.valueOf(k)
        .mod(Z.TWO))).add(1));
  }
}
