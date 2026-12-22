package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A331431 Triangle read by rows: T(n,k) = (-1)^(n+k)*(n+k+1)*binomial(n,k)*binomial(n+k,k) for n &gt;= k &gt;= 0.
 * @author Gregory Morse
 */
public class A331431 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A331431() {
    super(0, 0, 0, (n, k) ->
      Z.NEG_ONE.pow(Z.valueOf(n).add(k)).multiply(Z.valueOf(n).add(k).add(1))
        .multiply(Functions.BINOMIAL.z(Z.TWO.multiply(k), Z.valueOf(k)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(k), Z.valueOf(n).subtract(k))));
  }
}
