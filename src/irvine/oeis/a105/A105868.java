package irvine.oeis.a105;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A105868 Triangle read by rows, T(n,k) = C(n,k)*C(k,n-k).
 * @author Gregory Morse
 */
public class A105868 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A105868() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(k),
        Z.valueOf(n).subtract(k))));
  }
}
