package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A174105 Triangle T(n, k) = Sum_{j=0..10} (-1)^j * floor(binomial(n, k)/2^(n-j)), read by rows.
 * @author Gregory Morse
 */
public class A174105 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A174105() {
    super(0, 0, 0, (n, k) ->
      Integers.SINGLETON.sum(0, 10, j -> Z.NEG_ONE.pow(j)
        .multiply(new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))).divide(new Q(Z.TWO)
        .pow(Z.valueOf(n).subtract(j).longValueExact())).floor())));
  }
}
