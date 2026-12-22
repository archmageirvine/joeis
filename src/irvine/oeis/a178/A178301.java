package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A178301 Triangle T(n,k) = binomial(n,k)*binomial(n+k+1,n+1) read by rows, 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A178301 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A178301() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(k)
        .add(1), Z.valueOf(n).add(1))));
  }
}
