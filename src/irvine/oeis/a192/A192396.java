package irvine.oeis.a192;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A192396 Square array T(n, k) = floor(((k+1)^n - (1+(-1)^k)/2)/2) read by antidiagonals.
 * @author Gregory Morse
 */
public class A192396 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A192396() {
    super(0, 0, 0, 1, (n, k) ->
      new Q(Z.valueOf(k).add(1).pow(n)).subtract(new Q(Z.NEG_ONE.pow(k).add(1), 2)).divide(2).floor());
  }
}
