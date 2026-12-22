package irvine.oeis.a112;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A112326 Triangle read by rows: T(n,k)=2^k*binomial(2n-k,n-k), 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A112326 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A112326() {
    super(1, 1, 1, (n, k) ->
      Z.ONE.shiftLeft(k).multiply(Functions.BINOMIAL.z(Z.TWO.multiply(n).subtract(k), Z.valueOf(n)
        .subtract(k))));
  }
}
