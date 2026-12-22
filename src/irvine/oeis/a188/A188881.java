package irvine.oeis.a188;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A188881 Triangle of coefficients arising from an expansion of Integral( exp(exp(exp(x))), dx).
 * @author Gregory Morse
 */
public class A188881 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A188881() {
    super(1, 0, 0, (n, k) ->
      Functions.FACTORIAL.z(k).multiply(Functions.STIRLING1.z(Z.valueOf(n).add(1), Z.valueOf(k)
        .add(1)).abs()));
  }
}
