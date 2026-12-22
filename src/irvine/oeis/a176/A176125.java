package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176125 Triangle, read by rows, T(n, k) = 1 - floor(n*(n-1)/4) + floor(binomial(n-1,k-1) * binomial(n, k-1)/(2*k)).
 * @author Gregory Morse
 */
public class A176125 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176125() {
    super(3, 3, 2, (n, k) ->
      Z.ONE.subtract(new Q(Z.valueOf(n).subtract(1).multiply(n), 4).floor())
        .add(new Q(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k).subtract(1))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k).subtract(1))), Z.TWO
        .multiply(k)).floor()));
  }
}
