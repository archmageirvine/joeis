package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176564 Triangle T(n,m)= binomial(2*n,m) + binomial(2*n,n-m) -binomial(2*n,n) read by rows.
 * @author Gregory Morse
 */
public class A176564 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176564() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.TWO.multiply(n), Z.valueOf(k)).add(Functions.BINOMIAL.z(Z.TWO.multiply(n),
        Z.valueOf(n).subtract(k))).subtract(Functions.BINOMIAL.z(Z.TWO.multiply(n), Z.ZERO)
        .add(Functions.BINOMIAL.z(Z.TWO.multiply(n), Z.valueOf(n)))).add(1));
  }
}
