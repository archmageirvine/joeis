package irvine.oeis.a256;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A256268 Table of k-fold factorials, read by antidiagonals.
 * @author Gregory Morse
 */
public class A256268 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A256268() {
    super(0, 0, 0, 1, (n, k) ->
      Integers.SINGLETON.product(0, Z.valueOf(n).subtract(1).longValueExact(), j -> Z.valueOf(j)
        .multiply(k).add(1)));
  }
}
