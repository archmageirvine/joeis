package irvine.oeis.a174;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A174600 T(n,k) = 1 if the sum of +-k..+-n with arbitrary signs never equals zero, = 0 otherwise (lower triangle).
 * @author Gregory Morse
 */
public class A174600 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A174600() {
    super(1, 1, 1, (n, k) ->
      !new Q(Z.valueOf(n).add(1), 2).floor().mod(Z.TWO).equals(new Q(k, 2).floor()
        .mod(Z.TWO)) ? Z.ONE : (Z.valueOf(n).subtract(k)
        .mod(Z.TWO).equals(Z.ZERO) ? ((new Q(Z.valueOf(k)).compareTo(new Q(Z.valueOf(n).subtract(k), 2)
        .pow(2)) > 0) ? Z.ONE : Z.ZERO) : Z.ZERO));
  }
}
