package irvine.oeis.a322;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A322135 Table of truncated square pyramid numbers, read by antidiagonals.
 * @author Gregory Morse
 */
public class A322135 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A322135() {
    super(1, 1, 1, 1, (n, k) ->
      Integers.SINGLETON.sum(0, Z.valueOf(k).subtract(1).longValueExact(), i -> Z.valueOf(n).add(i)
        .square()));
  }
}
