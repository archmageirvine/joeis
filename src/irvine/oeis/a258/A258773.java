package irvine.oeis.a258;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A258773 Triangle read by rows, T(n,k) = (-1)^(n-k)*C(n,k)*k^n, for n &gt;= 0 and 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A258773 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A258773() {
    super(0, 0, 0, (n, k) ->
      Z.NEG_ONE.pow(Z.valueOf(n).subtract(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)))
        .multiply(Z.valueOf(k).pow(n)));
  }
}
