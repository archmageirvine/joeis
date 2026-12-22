package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176348 Triangle, read by rows: T(n, k) = binomial(n, k)*(1 + 2*(n+1) - (k+1)*floor((n+1)/(k+1)) - (n-k+1)* floor((n+1)/(n-k+1))).
 * @author Gregory Morse
 */
public class A176348 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176348() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Z.TWO.multiply(n).add(3)
        .subtract(Z.valueOf(k).add(1).multiply(new Q(Z.valueOf(n).add(1), Z.valueOf(k).add(1)).floor()))
        .subtract(Z.valueOf(n).subtract(k).add(1).multiply(new Q(Z.valueOf(n).add(1), Z.valueOf(n)
        .subtract(k).add(1)).floor()))));
  }
}
