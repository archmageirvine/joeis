package irvine.oeis.a338;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A338037 Triangle T(n,m) = C(2*m-1,m)*C(n+2*m-1,n-m).
 * @author Gregory Morse
 */
public class A338037 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A338037() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.TWO.multiply(k).subtract(1), Z.valueOf(k))
        .multiply(Functions.BINOMIAL.z(Z.TWO.multiply(k).add(n).subtract(1), Z.valueOf(n).subtract(k))));
  }
}
