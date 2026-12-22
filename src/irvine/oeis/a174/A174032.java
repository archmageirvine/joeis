package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A174032 Triangle T(n, k) = Sum_{j&gt;=0} floor(binomial(n, k)/2^j), read by rows.
 * @author Gregory Morse
 */
public class A174032 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A174032() {
    super(0, 0, 0, (n, k) ->
      Integers.SINGLETON.sum(0, Z.TWO.multiply(n).longValueExact(),
        j -> new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)), Z.ONE.shiftLeft(j)).floor()));
  }
}
