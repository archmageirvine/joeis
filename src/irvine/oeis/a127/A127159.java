package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A127159 Triangle T(n,k) with T(n,k) = A061554(n,k) + A107430(n,k).
 * @author Gregory Morse
 */
public class A127159 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A127159() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n), new Q(Z.valueOf(n).add(1).subtract(Z.NEG_ONE.pow(Z.valueOf(n)
        .subtract(k)).multiply(Z.valueOf(k).add(1))), 2).floor()).add(Functions.BINOMIAL.z(Z.valueOf(n),
        new Q(k, 2).floor())));
  }
}
