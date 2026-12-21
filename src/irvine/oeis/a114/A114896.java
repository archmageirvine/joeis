package irvine.oeis.a114;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A114896 A symmetrical triangle of weight coefficients using the Divisors Sigma function: t(n,m) = Sigma_0(n-m+1)*Sigma_0(m+1).
 * @author Gregory Morse
 */
public class A114896 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A114896() {
    super(0, 0, 0, (n, k) ->
      Functions.SIGMA.z(0, Z.valueOf(n).subtract(k).add(1)).multiply(Functions.SIGMA.z(0, Z.valueOf(k)
        .add(1))));
  }
}
