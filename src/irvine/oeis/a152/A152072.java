package irvine.oeis.a152;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A152072 Triangle read by rows: T(n, k) is the largest product of a partition of n into k positive integers.
 * @author Gregory Morse
 */
public class A152072 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A152072() {
    super(1, 1, 1, (n, k) ->
      Integers.SINGLETON.product(0, Z.valueOf(k).subtract(1).longValueExact(), i -> new Q(Z.valueOf(n)
        .add(i), k).floor()));
  }
}
