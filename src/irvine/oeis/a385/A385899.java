package irvine.oeis.a385;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A385899 Triangle read by rows: T(n, k, m) = binomial(n, k) * k^n * m^k * (-1)^(n - k) for m = 2.
 * @author Gregory Morse
 */
public class A385899 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A385899() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Z.valueOf(k).pow(n))
        .multiply(Z.ONE.shiftLeft(k)).multiply(Z.NEG_ONE.pow(Z.valueOf(n).subtract(k))));
  }
}
