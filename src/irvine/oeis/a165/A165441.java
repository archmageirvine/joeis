package irvine.oeis.a165;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A165441 Table T(k,n) read by antidiagonals: denominator of 1/min(n,k)^2 -1/max(n,k)^2.
 * @author Gregory Morse
 */
public class A165441 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A165441() {
    super(1, 1, 1, 1, (n, k) ->
      new Q(1, Z.valueOf(n).min(Z.valueOf(k)).square()).subtract(new Q(1, Z.valueOf(n).max(Z.valueOf(k))
        .square())).den());
  }
}
