package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A360858 Triangle read by rows. T(n, k) = binomial(n + 1, ceil(k/2)) * binomial(n, floor(k/2)).
 * @author Gregory Morse
 */
public class A360858 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A360858() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n).add(1), new Q(k, 2).ceiling())
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), new Q(k, 2).floor())));
  }
}
